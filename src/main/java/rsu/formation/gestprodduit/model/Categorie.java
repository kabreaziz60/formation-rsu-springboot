package rsu.formation.gestprodduit.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

@Entity
public class Categorie {
    @Id
    @GeneratedValue
    @NotNull
    private UUID id;

   @NotNull
    @Column(name = "cible")
    private String nom;

   //Générer Getter et setter
   public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
}
