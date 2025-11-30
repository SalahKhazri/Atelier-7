package ma.fstt.gestionemployer.Controller;

import ma.fstt.gestionemployer.Entitie.Employer;
import ma.fstt.gestionemployer.Service.EmployerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployerController {

    private final EmployerService service;

    public EmployerController(EmployerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Employer> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Employer getOne(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Employer create(@RequestBody Employer employee) {
        return service.save(employee);
    }

    @PutMapping("/{id}")
    public Employer update(@PathVariable Long id, @RequestBody Employer employee) {
        return service.update(id, employee);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
