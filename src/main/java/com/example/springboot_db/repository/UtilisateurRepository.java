package com.example.springboot_db.repository;
import com.example.springboot_db.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UtilisateurRepository extends JpaRepository<Utilisateur,Long> {
// Nous pouvons ajouter des méthodes de recherche personnalisées ici, par exemple :
    Utilisateur findByNom(String nom);
}