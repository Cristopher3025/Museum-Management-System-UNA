package museum.webservice.controller;

import museum.webservice.entities.CollectionM;
import museum.webservice.CollectionMRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/collections")
public class CollectionMController {

    @Autowired
    private CollectionMRepository repository;

    @GetMapping
    public List<CollectionM> getAllCollections() {
        return repository.findAll();
    }

    @PostMapping
    public CollectionM addCollections(@RequestBody CollectionM collections) {
        return repository.save(collections);
    }

    @PutMapping("/{id}")
    public CollectionM updateCollections(@PathVariable Long id, @RequestBody CollectionM collections) {
        collections.setCollectionid(id);
        return repository.save(collections);
    }

    @DeleteMapping("/{id}")
    public void deleteCollection(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
