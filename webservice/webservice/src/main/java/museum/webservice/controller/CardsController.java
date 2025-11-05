package museum.webservice.controller;

import museum.webservice.entities.Cards;
import museum.webservice.CardsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cards")
public class CardsController {

    @Autowired
    private CardsRepository repository;

    @GetMapping
    public List<Cards> getAllCards() {
        return repository.findAll();
    }

    @PostMapping
    public Cards addMuseum(@RequestBody Cards cards) {
        return repository.save(cards);
    }

    @PutMapping("/{id}")
    public Cards updateCards(@PathVariable Long id, @RequestBody Cards cards) {
        cards.setCardid(id);
        return repository.save(cards);
    }

    @DeleteMapping("/{id}")
    public void deleteCard(@PathVariable Long id) {
        repository.deleteById(id);
    }
}