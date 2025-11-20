package org.example.projet_covoiturage.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Trajet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String depart;
    private String destination;
    private int nbPlace;
    private int prix;
    private Date date;
    private Date date_pub;
    private String filename;
    private String type;











    @ManyToOne
    @JoinColumn(name = "utilisateur_auteur_id")
    @JsonIgnoreProperties({"trajets", "commentaires", "reservations"})
    private User utilisateurAuteur;




    @OneToMany(mappedBy = "trajetParent", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("trajetParent")
    private List<Commentaire> commentaires;


    @OneToMany(mappedBy = "trajet", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("trajet")
    private List<Reservation> reservations;


    public int getPrix() {
        return prix;
    }

    public void setPrix(int prix) {
        this.prix = prix;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDepart() {
        return depart;
    }

    public void setDepart(String depart) {
        this.depart = depart;
    }

    public int getNbPlace() {
        return nbPlace;
    }

    public void setNbPlace(int nbPlace) {
        this.nbPlace = nbPlace;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }














    public User getUtilisateurAuteur() {
        return utilisateurAuteur;
    }

    public void setUtilisateurAuteur(User utilisateurAuteur) {
        this.utilisateurAuteur = utilisateurAuteur;
    }

    public List<Commentaire> getCommentaires() {
        return commentaires;
    }

    public void setCommentaires(List<Commentaire> commentaires) {
        this.commentaires = commentaires;
    }







    public Date getDate_pub() {
        return date_pub;
    }

    public void setDate_pub(Date date_pub) {
        this.date_pub = date_pub;
    }
}
