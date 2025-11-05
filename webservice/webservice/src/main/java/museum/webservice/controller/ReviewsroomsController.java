package museum.webservice.controller;

import museum.webservice.entities.Reviewsrooms;
import museum.webservice.ReviewsroomsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reviewsrooms")
public class ReviewsroomsController {

    @Autowired
    private ReviewsroomsRepository repository;

    @GetMapping
    public List<Reviewsrooms> getAllReviewsRooms() {
        return repository.findAll();
    }

    @PostMapping
    public Reviewsrooms addReviewsRooms(@RequestBody Reviewsrooms review) {
        return repository.save(review);
    }

    @PutMapping("/{id}")
    public Reviewsrooms updateReviewRooms(@PathVariable Long id, @RequestBody Reviewsrooms review) {
        review.setReviewromid(id);
        return repository.save(review);
    }

    @DeleteMapping("/{id}")
    public void deleteRatingsReport(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
