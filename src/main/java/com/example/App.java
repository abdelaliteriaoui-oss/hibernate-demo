package com.example;

import com.example.model.Produit;
import com.example.model.Categorie;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.math.BigDecimal;
import java.util.List;

public class App {
    public static void main(String[] args) {
        // Création de l'EntityManagerFactory
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hibernate-demo");
        
        try {
            // Exercice 3 : Création des catégories
            Categorie catElectronique = creerCategorie(emf, "Électronique");
            Categorie catInformatique = creerCategorie(emf, "Informatique");

            // Insertion de produits avec catégories
            insererProduits(emf, catElectronique, catInformatique);

            // Exercice 1 : Mise à jour du prix
            mettreAJourPrix(emf, 1L, new BigDecimal("899.99"));

            // Exercice 2 : Suppression d'un produit
            supprimerProduit(emf, 3L);

            // Exercice 4 : Recherche par plage de prix
            rechercherParPlagePrix(emf, new BigDecimal("300"), new BigDecimal("1000"));

            // Lecture finale
            lireTousLesProduits(emf);

        } finally {
            emf.close();
        }
    }

    // ==================== EXERCICE 3 : Catégories ====================
    private static Categorie creerCategorie(EntityManagerFactory emf, String nom) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Categorie cat = new Categorie(nom);
            em.persist(cat);
            em.getTransaction().commit();
            System.out.println("Catégorie créée : " + cat);
            return cat;
        } finally {
            em.close();
        }
    }

    // ==================== Insertion des produits ====================
    private static void insererProduits(EntityManagerFactory emf, Categorie cat1, Categorie cat2) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Produit p1 = new Produit("Laptop", new BigDecimal("999.99"), cat1);
            Produit p2 = new Produit("Smartphone", new BigDecimal("499.99"), cat1);
            Produit p3 = new Produit("Souris", new BigDecimal("29.99"), cat2);
            Produit p4 = new Produit("Clavier", new BigDecimal("89.99"), cat2);

            em.persist(p1);
            em.persist(p2);
            em.persist(p3);
            em.persist(p4);

            em.getTransaction().commit();
            System.out.println("4 produits insérés avec succès !");
        } finally {
            em.close();
        }
    }

    // ==================== EXERCICE 1 : Mettre à jour le prix ====================
    private static void mettreAJourPrix(EntityManagerFactory emf, Long id, BigDecimal nouveauPrix) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Produit produit = em.find(Produit.class, id);
            if (produit != null) {
                BigDecimal ancienPrix = produit.getPrix();
                produit.setPrix(nouveauPrix);
                em.getTransaction().commit();
                System.out.println("Prix mis à jour : " + produit.getNom() +
                        " | Ancien : " + ancienPrix + " → Nouveau : " + nouveauPrix);
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // ==================== EXERCICE 2 : Supprimer un produit ====================
    private static void supprimerProduit(EntityManagerFactory emf, Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Produit produit = em.find(Produit.class, id);
            if (produit != null) {
                em.remove(produit);
                em.getTransaction().commit();
                System.out.println("Produit supprimé : " + produit.getNom() + " (ID=" + id + ")");
            } else {
                System.out.println("Produit avec ID=" + id + " non trouvé.");
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // ==================== EXERCICE 4 : Recherche par plage de prix ====================
    private static void rechercherParPlagePrix(EntityManagerFactory emf, BigDecimal min, BigDecimal max) {
        EntityManager em = emf.createEntityManager();
        try {
            List<Produit> produits = em.createQuery(
                    "SELECT p FROM Produit p WHERE p.prix BETWEEN :min AND :max ORDER BY p.prix",
                    Produit.class)
                    .setParameter("min", min)
                    .setParameter("max", max)
                    .getResultList();

            System.out.println("\n=== Produits entre " + min + " et " + max + " ===");
            for (Produit p : produits) {
                System.out.println(p);
            }
        } finally {
            em.close();
        }
    }

    // ==================== Lecture de tous les produits ====================
    private static void lireTousLesProduits(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        try {
            List<Produit> produits = em.createQuery("SELECT p FROM Produit p", Produit.class)
                                       .getResultList();

            System.out.println("\n=== Liste finale des produits ===");
            for (Produit p : produits) {
                System.out.println(p);
            }
        } finally {
            em.close();
        }
    }
}