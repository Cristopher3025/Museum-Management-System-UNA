package museum.webservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import museum.webservice.entities.Cards;

@Repository  
public interface CardsRepository extends JpaRepository<Cards, Long> {
}
