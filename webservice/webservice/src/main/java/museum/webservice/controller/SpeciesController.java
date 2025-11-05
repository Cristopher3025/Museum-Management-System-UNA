package museum.webservice.controller;
import museum.webservice.entities.Species;
import museum.webservice.SpeciesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/species")
public class SpeciesController {

    @Autowired
    private SpeciesRepository repository;

    @GetMapping
    public List<Species> getAllCards() {
        return repository.findAll();
    }

    @PostMapping
    public Species addSpecies(@RequestBody Species species) {
        return repository.save(species);
    }

    @PutMapping("/{id}")
    public Species updateSpecie(@PathVariable Long id, @RequestBody Species species) {
        species.setSpecieid(id);
        return repository.save(species);
    }

    @DeleteMapping("/{id}")
    public void deleteSpecie(@PathVariable Long id) {
        repository.deleteById(id);
    }
}