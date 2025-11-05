
package museum.webservice.controller;

import museum.webservice.entities.Museum;
import museum.webservice.MuseumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/museums")
public class MuseumController {

    @Autowired
    private MuseumRepository repository;

    @GetMapping
    public List<Museum> getAllMuseums() {
        return repository.findAll();
    }

    @PostMapping
    public Museum addMuseum(@RequestBody Museum museum) {
        return repository.save(museum);
    }

    @PutMapping("/{id}")
    public Museum updateMuseum(@PathVariable Long id, @RequestBody Museum museum) {
        museum.setMuseumid(id);
        return repository.save(museum);
    }

    @DeleteMapping("/{id}")
    public void deleteMuseum(@PathVariable Long id) {
        repository.deleteById(id);
    }
}