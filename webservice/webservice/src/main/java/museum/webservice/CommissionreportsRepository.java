package museum.webservice;

import museum.webservice.entities.Commissionreports;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommissionreportsRepository extends JpaRepository<Commissionreports, Long> {
}
