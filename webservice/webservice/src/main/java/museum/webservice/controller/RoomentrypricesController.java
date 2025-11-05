package museum.webservice.controller;

import museum.webservice.entities.Roomentryprices;
import museum.webservice.RoomentrypricesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/prices")
public class RoomentrypricesController {

    @Autowired
    private RoomentrypricesRepository repository;

    @GetMapping
    public List<Roomentryprices> getAllRoomPrices() {
        return repository.findAll();
    }

    @PostMapping
    public Roomentryprices addRoomPrices(@RequestBody Roomentryprices roomPrices) {
        return repository.save(roomPrices);
    }

    @PutMapping("/{id}")
    public Roomentryprices updateSpecie(@PathVariable Long id, @RequestBody Roomentryprices roomPrices) {
        roomPrices.setRoomentrypriceid(id);
        return repository.save(roomPrices);
    }

    @DeleteMapping("/{id}")
    public void deleteSpecie(@PathVariable Long id) {
        repository.deleteById(id);
    }
}