package museum.webservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import museum.webservice.entities.Room;

@Repository  
public interface RoomRepository extends JpaRepository<Room, Long> {
}
