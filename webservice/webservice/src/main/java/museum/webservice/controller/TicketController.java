package museum.webservice.controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import museum.webservice.entities.Ticket;
import museum.webservice.TicketRepository;
import museum.webservice.CardsRepository;
import museum.webservice.MuseumRepository;
import museum.webservice.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @Autowired private TicketRepository repository;
    @Autowired private CardsRepository cardsRepository;
    @Autowired private MuseumRepository museumRepository;
    @Autowired private RoomRepository roomRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @GetMapping
    public List<Ticket> getAllTickets() {
        return repository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> addTicket(@RequestBody Ticket ticket) {
        try {
            // Rehidratar relaciones por ID
            if (ticket.getCardid() != null && ticket.getCardid().getCardid() != null) {
                ticket.setCardid(cardsRepository.findById(ticket.getCardid().getCardid()).orElse(null));
            }
            if (ticket.getMuseumid() != null && ticket.getMuseumid().getMuseumid() != null) {
                ticket.setMuseumid(museumRepository.findById(ticket.getMuseumid().getMuseumid()).orElse(null));
            }
            if (ticket.getRoomid() != null && ticket.getRoomid().getRoomid() != null) {
                ticket.setRoomid(roomRepository.findById(ticket.getRoomid().getRoomid()).orElse(null));
            }

            if (ticket.getCardid() == null) {
                return ResponseEntity.badRequest().body("Tarjeta inválida.");
            }
            if (ticket.getPricetotalticket() == null) {
                return ResponseEntity.badRequest().body("El precio total del ticket es requerido.");
            }

            // Calcular comisión (porcentaje en CARD.COMISION, ej. 3.50 = 3.5%)
            BigDecimal porcentaje = ticket.getCardid().getCardcomision();
            if (porcentaje == null) porcentaje = BigDecimal.ZERO;

            BigDecimal totalTicket = BigDecimal.valueOf(ticket.getPricetotalticket());
            BigDecimal comision = totalTicket
                    .multiply(porcentaje)
                    .divide(BigDecimal.valueOf(100), 2, java.math.RoundingMode.HALF_UP);

            ticket.setComisioncalculatecard(comision.longValue()); // si la columna es NUMBER(…)-> long

            Ticket saved = repository.save(ticket);
            return ResponseEntity.ok(saved);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Error al guardar ticket: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Ticket updateTicket(@PathVariable Long id, @RequestBody Ticket tickets) {
        tickets.setTicketid(id);
        return repository.save(tickets);
    }

    @DeleteMapping("/{id}")
    public void deleteTicket(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @GetMapping("/byQR/{code}")
    public Ticket getTicketByCode(@PathVariable String code) {
        return repository.findByCodeqrIgnoreCase(code).orElse(null);
    }

    /**
     * Suma de comisiones por rango de fechas y tarjeta.
     * Usa TICKET.DATETOVISIT (DATE/TIMESTAMP), NO la cadena DATEVISIT.
     * Ejemplo de uso:
     *   /api/tickets/commission-sum?start=2025-11-01&end=2025-11-30&cardId=1
     */
    @GetMapping("/commission-sum")
    public BigDecimal getSumCommissionByDateAndCard(
            @RequestParam("start") @DateTimeFormat(pattern = "yyyy-MM-dd") Date start,
            @RequestParam("end")   @DateTimeFormat(pattern = "yyyy-MM-dd") Date end,
            @RequestParam("cardId") Long cardId) {

        try {
            String sql = """
                SELECT COALESCE(SUM(t.comisioncalculatecard), 0)
                FROM TICKET t
                WHERE t.datetovisit BETWEEN :start AND :end
                  AND t.cardid = :cardId
            """;

            Query query = entityManager.createNativeQuery(sql);
            query.setParameter("start", new java.sql.Date(start.getTime()));
            query.setParameter("end",   new java.sql.Date(end.getTime()));
            query.setParameter("cardId", cardId);

            Object result = query.getSingleResult();
            BigDecimal total = (result != null) ? new BigDecimal(result.toString()) : BigDecimal.ZERO;

            return total;

        } catch (Exception e) {
            e.printStackTrace();
            return BigDecimal.ZERO;
        }
    }
}
