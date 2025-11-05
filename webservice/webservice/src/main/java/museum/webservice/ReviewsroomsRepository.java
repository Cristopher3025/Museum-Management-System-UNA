package museum.webservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import museum.webservice.entities.Reviewsrooms;

@Repository  
public interface ReviewsroomsRepository extends JpaRepository<Reviewsrooms, Long> {
}
