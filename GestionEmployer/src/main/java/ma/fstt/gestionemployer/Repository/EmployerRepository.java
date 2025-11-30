package ma.fstt.gestionemployer.Repository;

import ma.fstt.gestionemployer.Entitie.Employer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployerRepository extends JpaRepository<Employer, Long> {
}
