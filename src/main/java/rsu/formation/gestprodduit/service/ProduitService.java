package rsu.formation.gestprodduit.service;

import org.springframework.stereotype.Service;
import rsu.formation.gestprodduit.model.Produit;
import rsu.formation.gestprodduit.repository.ProduitRepository;
import java.util.List;
import java.util.UUID;


@Service
public class ProduitService {
    private final ProduitRepository produitRepository;

    public ProduitService(ProduitRepository produitRepository){
	this. produitRepository= produitRepository ;
   }

    public List<Produit> findAll() {
        return produitRepository.findAll();
    }

    public Produit save(Produit produit) {
        return produitRepository.save(produit);
    }

    public Produit findById(UUID id) {
        return produitRepository.findById(id).orElseThrow();
    }

    public void delete(UUID id) {
        produitRepository.deleteById(id);
    }
}
