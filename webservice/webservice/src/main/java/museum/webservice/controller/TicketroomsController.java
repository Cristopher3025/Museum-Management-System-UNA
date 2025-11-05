package museum.webservice.controller;

import museum.webservice.entities.Ticketrooms;
import museum.webservice.TicketroomsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ticketsrooms")
public class TicketroomsController {

    @Autowired
    private TicketroomsRepository repository;

    @GetMapping
    public List<Ticketrooms> getAllTicketsRooms() {
        return repository.findAll();
    }

    @PostMapping
    public Ticketrooms addTicketRooms(@RequestBody Ticketrooms ticketsRooms) {
        return repository.save(ticketsRooms);
    }

    @PutMapping("/{id}")
    public Ticketrooms updateTicketRooms(@PathVariable Long id, @RequestBody Ticketrooms ticketsRooms) {
        ticketsRooms.setTicketroomid(id);
        return repository.save(ticketsRooms);
    }

    @DeleteMapping("/{id}")
    public void deleteTicketRooms(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
