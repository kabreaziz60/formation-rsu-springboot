package rsu.formation.gestprodduit.model;

import java.util.UUID;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;


@Entity
public class Produit {
    @Id
    @GeneratedValue
   @NotNull
    private UUID id;

   @NotNull
    private String nom;

   @NotNull
    private double prix;

    @ManyToOne
    @JoinColumn(name = "categorie_id")
   @NotNull
    private Categorie categorie;

    //Generer getter et setter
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
    public double getPrix() {
        return prix;
    }
    public void setPrix(double prix) {
        this.prix = prix;
    }
    public Categorie getCategorie() {
        return categorie;
    }
    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }
    public Produit orElseThrow() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'orElseThrow'");
    }

}
