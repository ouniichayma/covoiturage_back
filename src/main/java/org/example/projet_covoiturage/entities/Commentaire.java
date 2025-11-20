package org.example.projet_covoiturage.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.Date;


@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Commentaire {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String contenu;
    private Date datePublication;




    private int likes;
    private int dislikes;






    @ManyToOne
    @JoinColumn(name = "trajet_parent_id")
    @JsonIgnoreProperties("commentaires")
    private Trajet trajetParent;

    @ManyToOne
    @JoinColumn(name = "utilisateur_auteur_id")
    @JsonIgnoreProperties({"commentaires", "trajets", "reservations"})
    private User utilisateurAuteur;







    public Commentaire(Long id, String contenu, Date datePublication) {
        this.id = id;
        this.contenu = contenu;
        this.datePublication = datePublication;
    }

    public Commentaire() {
        // Default constructor
    }


    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContenu() {
        return contenu;
    }

    public void setContenu(String contenu) {
        this.contenu = contenu;
    }

    public int getDislikes() {
        return dislikes;
    }

    public void setDislikes(int dislikes) {
        this.dislikes = dislikes;
    }



    public Trajet getTrajetParent() {
        return trajetParent;
    }

    public void setTrajetParent(Trajet trajetParent) {
        this.trajetParent = trajetParent;
    }

    public User getUtilisateurAuteur() {
        return utilisateurAuteur;
    }

    public void setUtilisateurAuteur(User utilisateurAuteur) {
        this.utilisateurAuteur = utilisateurAuteur;
    }




    public Date getDatePublication() {
        return datePublication;
    }

    public void setDatePublication(Date datePublication) {
        this.datePublication = datePublication;
    }



}
