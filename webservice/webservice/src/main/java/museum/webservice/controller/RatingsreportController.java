package museum.webservice.controller;

import museum.webservice.entities.Ratingsreport;
import museum.webservice.RatingsreportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ratingsreport")
public class RatingsreportController {

    @Autowired
    private RatingsreportRepository repository;

    @GetMapping
    public List<Ratingsreport> getAllRatingsReport() {
        return repository.findAll();
    }

    @PostMapping
    public Ratingsreport addRatingsReport(@RequestBody Ratingsreport rating) {
        return repository.save(rating);
    }

    @PutMapping("/{id}")
    public Ratingsreport updateRatingsReport(@PathVariable Long id, @RequestBody Ratingsreport rating) {
        rating.setRatingreportid(id);
        return repository.save(rating);
    }

    @DeleteMapping("/{id}")
    public void deleteRatingsReport(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
