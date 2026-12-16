package fr.btsciel;

import java.io.Serializable;

/**
 * Classe représentant une personne
 */
public class Personne implements Serializable {
    /**
     * Genre de la personne
     */
    private Genre genre;
    /**
     * Nom de la personne
     */
    private String nom;
    /**
     * Prénom de la personne
     */
    private String prenom;

    /**
     * Constructeur de la classe Personne
     * @param genre le genre de la personne
     * @param nom le nom de la personne
     * @param prenom le prénom de la personne
     */
    public Personne(Genre genre, String nom, String prenom) {
        this.setGenre(genre);
        this.setNom(nom);
        this.setPrenom(prenom);
    }

    /**
     * Méthode pour obtenir le genre de la personne
     * @return le genre de la personne
     */
    public Genre getGenre() {
        return this.genre;
    }

    /**
     * Méthode pour obtenir le nom de la personne
     * @return le nom de la personne
     */
    public String getNom() {
        return this.nom;
    }

    /**
     * Méthode pour obtenir le prénom de la personne
     * @return le prénom de la personne
     */
    public String getPrenom() {
        return this.prenom;
    }

    /**
     * Méthode pour définir le genre de la personne
     * @param genre le genre de la personne
     */
    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    /**
     * Méthode pour définir le nom de la personne
     * @param nom le nom de la personne
     */
    public void setNom(String nom) {
        this.nom = nom.toUpperCase();
    }

    /**
     * Méthode pour définir le prénom de la personne
     * @param prenom le prénom de la personne
     */
    public void setPrenom(String prenom) {
        this.prenom = prenom.substring(0, 1).toUpperCase() + prenom.substring(1).toLowerCase();
    }
}
