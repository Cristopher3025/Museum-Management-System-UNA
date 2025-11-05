package museum.webservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import museum.webservice.entities.Museum;

@Repository  
public interface MuseumRepository extends JpaRepository<Museum, Long> {
}
