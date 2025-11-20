package org.example.projet_covoiturage.repositories;

import org.example.projet_covoiturage.entities.Commentaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CommentaireRepository  extends JpaRepository<Commentaire, Long> {
    @Query("SELECT new Commentaire(c.id, c.contenu, c.datePublication) " +
            "FROM Commentaire c")
    List<Commentaire> findAllComments();

}
