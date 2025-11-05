package museum.webservice.controller;

import museum.webservice.entities.Averagereview;
import museum.webservice.AveragereviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/averagereview")
public class AveragereviewController {

    @Autowired
    private AveragereviewRepository repository;

    @GetMapping
    public List<Averagereview> getAllAverageReview() {
        return repository.findAll();
    }

    @PostMapping
    public Averagereview addMuseum(@RequestBody Averagereview review) {
        return repository.save(review);
    }

    @PutMapping("/{id}")
    public Averagereview updateCards(@PathVariable Long id, @RequestBody Averagereview review) {
        review.setAvergarereviewid(id);
        return repository.save(review);
    }

    @DeleteMapping("/{id}")
    public void deleteAverageReview(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
