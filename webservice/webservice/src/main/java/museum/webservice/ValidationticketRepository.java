package museum.webservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import museum.webservice.entities.Validationticket;

@Repository  // opcional, pero recomendable
public interface ValidationticketRepository extends JpaRepository<Validationticket, Long> {
}
