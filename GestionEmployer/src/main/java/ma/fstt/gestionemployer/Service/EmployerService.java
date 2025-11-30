package ma.fstt.gestionemployer.Service;

import ma.fstt.gestionemployer.Entitie.Employer;

import java.util.List;

public interface EmployerService {
    List<Employer> getAll();
    Employer getById(Long id);
    Employer save(Employer employee);
    Employer update(Long id, Employer employee);
    void delete(Long id);
}
