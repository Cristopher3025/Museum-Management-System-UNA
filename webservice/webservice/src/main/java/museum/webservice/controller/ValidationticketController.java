package museum.webservice.controller;

import museum.webservice.entities.Validationticket;
import museum.webservice.ValidationticketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/validationtickets")
public class ValidationticketController {

    @Autowired
    private ValidationticketRepository repository;

    @GetMapping
    public List<Validationticket> getAllValidationTickets() {
        return repository.findAll();
    }

    @PostMapping
    public Validationticket addValidationTickets(@RequestBody Validationticket validationTickets) {
        return repository.save(validationTickets);
    }

    @PutMapping("/{id}")
    public Validationticket updateValidationTickets(@PathVariable Long id, @RequestBody Validationticket validationTickets) {
        validationTickets.setValidationticketid(id);
        return repository.save(validationTickets);
    }

    @DeleteMapping("/{id}")
    public void deleteValidationTickets(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
