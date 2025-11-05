package museum.webservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import museum.webservice.entities.CollectionM;

@Repository  
public interface CollectionMRepository extends JpaRepository<CollectionM, Long> {
}
