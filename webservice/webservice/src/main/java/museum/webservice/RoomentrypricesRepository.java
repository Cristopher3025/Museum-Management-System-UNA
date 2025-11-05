package museum.webservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import museum.webservice.entities.Roomentryprices;

@Repository  
public interface RoomentrypricesRepository extends JpaRepository<Roomentryprices, Long> {
}
