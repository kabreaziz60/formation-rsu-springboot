package rsu.formation.gestprodduit.controler;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import rsu.formation.gestprodduit.model.Categorie;
import rsu.formation.gestprodduit.service.CategorieService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/categories")
public class CategorieControler {
    private final CategorieService categorieService;
    public CategorieControler(CategorieService categorieService) {
        this.categorieService = categorieService;
    }

    @GetMapping
    public List<Categorie> getAll() {
        return categorieService.findAll();
    }

    @GetMapping("/{id}")
    public Categorie getById(@PathVariable UUID id) {
        return categorieService.findById(id);
    }

    @PostMapping
    public Categorie create(@RequestBody Categorie categorie) {
        return categorieService.save(categorie);
    }

    @PutMapping("/{id}")
    public Categorie update(@PathVariable UUID id, @RequestBody Categorie categorie) {
        categorie.setId(id);
        return categorieService.save(categorie);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        categorieService.delete(id);
    }
    
}
