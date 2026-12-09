package fr.btsciel;

import java.time.LocalTime;

public class Coureur extends Personne {
    private Categorie categorie;
    private LocalTime temps;
    private int id;

    public Coureur(Genre genre, String nom, String prenom, Categorie categorie, LocalTime temps, int id) {
        super(genre, nom, prenom);
        this.setCategorie(categorie);
        this.setTemps(temps);
        this.setId(id);
    }

    public Categorie getCategorie() {
        return this.categorie;
    }

    public LocalTime getTemps() {
        return this.temps;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    public void setTemps(LocalTime temps) {
        this.temps = temps;
    }
}
