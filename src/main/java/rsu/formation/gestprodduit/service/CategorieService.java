package rsu.formation.gestprodduit.service;

import org.springframework.stereotype.Service;
import rsu.formation.gestprodduit.model.Categorie;
import rsu.formation.gestprodduit.model.Produit;
import rsu.formation.gestprodduit.repository.CategorieRepository;
import java.util.List;
import java.util.UUID;


@Service
public class CategorieService {
    private final CategorieRepository categorieRepository;

    public CategorieService(CategorieRepository categorieRepository){
	this.categorieRepository= categorieRepository ;
   }

    public List<Categorie> findAll() {
        return categorieRepository.findAll();
    }

    public Categorie save(Categorie categorie) {
        return categorieRepository.save(categorie);
    }

    public Categorie findById(UUID id) {
        return categorieRepository.findById(id).orElseThrow();
    }

    public void delete(UUID id) {
        categorieRepository.deleteById(id);
    }

    public Produit save(Produit produit) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'save'");
    }
}
