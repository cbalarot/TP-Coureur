package fr.btsciel;

import java.io.Serializable;

public class Personne implements Serializable {
    private Genre genre;
    private String nom;
    private String prenom;

    public Personne(Genre genre, String nom, String prenom) {
        this.setGenre(genre);
        this.setNom(nom);
        this.setPrenom(prenom);
    }

    public Genre getGenre() {
        return this.genre;
    }

    public String getNom() {
        return this.nom;
    }

    public String getPrenom() {
        return this.prenom;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public void setNom(String nom) {
        this.nom = nom.toUpperCase();
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom.substring(0, 1).toUpperCase() + prenom.substring(1).toLowerCase();
    }
}
