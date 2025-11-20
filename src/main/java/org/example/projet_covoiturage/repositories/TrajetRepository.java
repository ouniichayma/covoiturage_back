package org.example.projet_covoiturage.repositories;

import org.example.projet_covoiturage.entities.Trajet;
import org.example.projet_covoiturage.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TrajetRepository extends JpaRepository<Trajet, Long> {


    // Modify your query to fetch only the necessary fields
    @Query("SELECT DISTINCT t FROM Trajet t LEFT JOIN FETCH t.utilisateurAuteur LEFT JOIN FETCH t.commentaires")
    List<Trajet> findAllTrajets();

    @Query("SELECT t FROM Trajet t WHERE (:nom IS NULL OR t.utilisateurAuteur.nom = :nom) " +
            "AND (:sujet IS NULL OR t.depart LIKE %:depart%) " +
            "AND (:description IS NULL OR t.destination LIKE %:destination%)")
    List<Trajet> searchTrajets(@Param("nom") String nom,
                               @Param("destination") String sujet,
                               @Param("destination") String description);



    List<Trajet> findByUtilisateurAuteur(User utilisateur);



}
