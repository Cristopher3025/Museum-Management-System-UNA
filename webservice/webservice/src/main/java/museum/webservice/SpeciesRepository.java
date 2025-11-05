package museum.webservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import museum.webservice.entities.Species;

@Repository  
public interface SpeciesRepository extends JpaRepository<Species, Long> {
}
