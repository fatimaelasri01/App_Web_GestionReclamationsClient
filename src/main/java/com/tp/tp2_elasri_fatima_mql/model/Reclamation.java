package com.tp.tp2_elasri_fatima_mql.model;

import java.util.Date;

public class Reclamation {
    private Integer idReclamation;
    private String objet;
    private String description;
    private Date dateCreation;
    private String statut;
    private String reponse;
    private Utilisateur utilisateur;

    public Reclamation() {
    }

    public Reclamation(int idReclamation,String objet, String description, Date dateCreation, String statut, String reponse, Utilisateur utilisateur) {
        this.idReclamation = idReclamation;
        this.objet = objet;
        this.description = description;
        this.dateCreation = dateCreation;
        this.statut = statut;
        this.reponse = reponse;
        this.utilisateur = utilisateur;
    }

    public Integer getIdReclamation() {
        return idReclamation;
    }

    public void setIdReclamation(Integer idReclamation) {
        this.idReclamation = idReclamation;
    }

    public String getObjet() {
        return objet;
    }

    public void setObjet(String objet) {
        this.objet = objet;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getReponse() {
        return reponse;
    }

    public void setReponse(String reponse) {
        this.reponse = reponse;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

}
