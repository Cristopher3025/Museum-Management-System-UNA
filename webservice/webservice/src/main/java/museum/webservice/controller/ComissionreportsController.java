package museum.webservice.controller;

import museum.webservice.entities.Commissionreports;
import museum.webservice.CommissionreportsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/comissionreports")
public class ComissionreportsController {

    @Autowired
    private CommissionreportsRepository repository;

    @GetMapping
    public List<Commissionreports> getAllComissionReports() {
        return repository.findAll();
    }

    @PostMapping
    public Commissionreports addComissionReports(@RequestBody Commissionreports comission) {
        return repository.save(comission);
    }

    @PutMapping("/{id}")
    public Commissionreports updateComissionReports(@PathVariable Long id, @RequestBody Commissionreports comission) {
        comission.setCommisionreportid(id);
        return repository.save(comission);
    }

    @DeleteMapping("/{id}")
    public void deleteCommisionReports(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
