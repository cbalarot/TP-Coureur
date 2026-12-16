package fr.btsciel;

import java.time.LocalTime;

/**
 * Classe représentant un coureur, héritant de la classe Personne
 */
public class Coureur extends Personne {
    /**
     * Catégorie du coureur
     */
    private Categorie categorie;
    /**
     * Temps du coureur
     */
    private LocalTime temps;
    /**
     * Identifiant du coureur (interne piouyr la gestion des modifications et des suppression)
     */
    private int id;

    /**
     * Constructeur de la classe Coureur
     * @param genre le genre du coureur
     * @param nom le nom du coureur
     * @param prenom le prénom du coureur
     * @param categorie la catégorie du coureur
     * @param temps le temps du coureur
     * @param id l'identifiant du coureur
     */
    public Coureur(Genre genre, String nom, String prenom, Categorie categorie, LocalTime temps, int id) {
        super(genre, nom, prenom);
        this.setCategorie(categorie);
        this.setTemps(temps);
        this.setId(id);
    }

    /**
     * Getter de la catégorie du coureur
     * @return la catégorie du coureur
     */
    public Categorie getCategorie() {
        return this.categorie;
    }

    /**
     * Getter du temps du coureur
     * @return le temps du coureur
     */
    public LocalTime getTemps() {
        return this.temps;
    }

    /**
     * Getter de l'identifiant du coureur
     * @return l'identifiant du coureur
     */
    public int getId() {
        return this.id;
    }

    /**
     * Setter de l'identifiant du coureur
     * @param id l'identifiant du coureur
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Setter de la catégorie du coureur
     * @param categorie la catégorie du coureur
     */
    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    /**
     * Setter du temps du coureur
     * @param temps le temps du coureur
     */
    public void setTemps(LocalTime temps) {
        this.temps = temps;
    }
}
