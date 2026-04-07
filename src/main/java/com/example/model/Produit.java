package com.example.model;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
public class Produit {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nom;
    private BigDecimal prix;
    
    @ManyToOne(fetch = FetchType.LAZY)   // Relation ManyToOne
    @JoinColumn(name = "categorie_id")
    private Categorie categorie;
    
    // Constructeur par défaut requis par JPA
    public Produit() {
    }
    
    public Produit(String nom, BigDecimal prix, Categorie categorie) {
        this.nom = nom;
        this.prix = prix;
        this.categorie = categorie;
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public BigDecimal getPrix() {
        return prix;
    }
    
    public void setPrix(BigDecimal prix) {
        this.prix = prix;
    }
    
    public Categorie getCategorie() { return categorie; }
    public void setCategorie(Categorie categorie) { this.categorie = categorie; }

    @Override
    public String toString() {
        return "Produit{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prix=" + prix +
                ", categorie=" + (categorie != null ? categorie.getNom() : "Aucune") +
                '}';
    }
}