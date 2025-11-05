package museum.webservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import museum.webservice.entities.Ratingsreport;

@Repository
public interface RatingsreportRepository extends JpaRepository<Ratingsreport, Long> {
}
