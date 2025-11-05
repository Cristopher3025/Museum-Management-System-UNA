package museum.webservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import museum.webservice.entities.Themes;

@Repository  
public interface ThemesRepository extends JpaRepository<Themes, Long> {
}
