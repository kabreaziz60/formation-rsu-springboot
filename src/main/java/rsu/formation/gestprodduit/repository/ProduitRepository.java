package rsu.formation.gestprodduit.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import rsu.formation.gestprodduit.model.Produit;
import org.springframework.stereotype.Repository;

@Repository

public interface ProduitRepository extends JpaRepository<Produit, UUID> { 

}