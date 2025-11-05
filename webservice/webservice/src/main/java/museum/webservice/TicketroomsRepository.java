package museum.webservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import museum.webservice.entities.Ticketrooms;

@Repository
public interface TicketroomsRepository extends JpaRepository<Ticketrooms, Long> {
}
