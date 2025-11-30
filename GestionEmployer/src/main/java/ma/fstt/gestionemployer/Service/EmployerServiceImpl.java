package ma.fstt.gestionemployer.Service;

import ma.fstt.gestionemployer.Entitie.Employer;
import ma.fstt.gestionemployer.Repository.EmployerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployerServiceImpl implements EmployerService {
    private final EmployerRepository repository;

    public EmployerServiceImpl(EmployerRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Employer> getAll() {
        return repository.findAll();
    }

    @Override
    public Employer getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Employer save(Employer employee) {
        return repository.save(employee);
    }

    @Override
    public Employer update(Long id, Employer employee) {
        Employer e = getById(id);
        if (e == null) return null;

        e.setNom(employee.getNom());
        e.setPrenom(employee.getPrenom());
        e.setEmail(employee.getEmail());
        e.setSalary(employee.getSalary());

        return repository.save(e);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
