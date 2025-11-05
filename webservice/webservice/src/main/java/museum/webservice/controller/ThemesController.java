package museum.webservice.controller;

import museum.webservice.entities.Themes;
import museum.webservice.ThemesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/themes")
public class ThemesController {

    @Autowired
    private ThemesRepository repository;

    @GetMapping
    public List<Themes> getAllThemes() {
        return repository.findAll();
    }

    @PostMapping
    public Themes addThemes(@RequestBody Themes themes) {
        return repository.save(themes);
    }

    @PutMapping("/{id}")
    public Themes updateThemes(@PathVariable Long id, @RequestBody Themes themes) {
        themes.setThemeid(id);
        return repository.save(themes);
    }

    @DeleteMapping("/{id}")
    public void deleteTheme(@PathVariable Long id) {
        repository.deleteById(id);
    }
}