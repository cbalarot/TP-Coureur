package fr.btsciel;

import fr.btsciel.clavier.In;

import java.io.IOException;
import java.time.LocalTime;
import java.util.ArrayList;

/**
 * Classe représentant d'entré du programme
 *
 * @author Clement Balarot (@cleboost)
 * @version 1.0
 */
public class Ihm {
    /**
     * Tableau contenant les différentes options du menu
     */
    public static final String[] OPT = {
            "Afficher par ordre alphabétique de leur nom croissant",  //1
            "Afficher par ordre alphabétique de leur nom décroissant", //2
            "Afficher par ordre alphabétique de leur prénom croissant", //3
            "Afficher par ordre alphabétique de leur prénom décroissant", //4
            "Afficher par ordre de classement croissant", //5
            "Afficher par ordre de classement décroissant", //6
            "Ajouter un coureur", //7
            "Supprimer un coureur", //8
            "Modifier un coureur", //9
            "Sauvegarder la liste des coureurs", //10
            "Différence de temps entre deux coureurs" //11
    };

    /**
     * Point d'entrée de l'application
     *
     * @param args arguments de la ligne de commande
     */
    static void main(String[] args) {
        try {
            //On choisit avec quelle fonction on veut charger les données
            Course.loadBinFile();
            //Course.loadFile();
        } catch (Exception e) {
            System.out.println("Y a une erreur" + e);
        }

        do {
            showMenu();
            System.out.print("\n".repeat(2));
            System.out.print("Entrez votre choix : ");

            switch (In.readInteger()) {
                case 1:
                    showArray(Course.getSortByName());
                    break;
                case 2:
                    showArray(Course.getSortByNameRev());
                    break;
                case 3:
                    showArray(Course.getSortByFirstName());
                    break;
                case 4:
                    showArray(Course.getSortByFirstNameRev());
                    break;
                case 5:
                    showArray(Course.getSortByRank());
                    break;
                case 6:
                    showArray(Course.getSortByRankRev());
                    break;
                case 7:
                    System.out.print("Le sexe de votre coureur [F/M] : ");
                    String genreString = In.readString();
                    assert genreString != null;
                    Genre genre = Genre.valueOf(genreString.toUpperCase());
                    System.out.print("Le nom de votre coureur : ");
                    String nom = In.readString();
                    System.out.print("Le prénom de votre coureur : ");
                    String prenom = In.readString();
                    System.out.print("La catégorie de votre coureur [ELITE_1-2/M1-9] : ");
                    String categorieString = In.readString();
                    assert categorieString != null;
                    Categorie categorie = Categorie.valueOf(categorieString.toUpperCase());
                    System.out.print("Le temps de votre coureur : ");
                    int temps = In.readInteger();
                    Course.addRunner(genre, nom, prenom, categorie, temps);
                    break;
                case 8:
                    System.out.print("Entrez l'identifiant du coureur à supprimer : ");
                    Course.removeRunner(In.readInteger());
                    System.out.println("Le coureur a été supprimé avec succès");
                    break;
                case 9:
                    System.out.print("Entrez l'identifiant du coureur à modifier :");
                    Coureur c = Course.getRunner(In.readInteger());
                    System.out.println("Informations : ");
                    System.out.println("ID : " + c.getId());
                    System.out.println("Genre : " + c.getGenre());
                    System.out.println("Nom : " + c.getNom());
                    System.out.println("Prénom : " + c.getPrenom());
                    System.out.println("Catégorie : " + c.getCategorie());
                    System.out.println("Temps : " + c.getTemps());
                    System.out.println();
                    System.out.println();

                    System.out.print("Voulez vous changer le genre ? (o/n)");
                    String choix = In.readString();
                    if (choix.equals("o")) {
                        System.out.print("Entrez le nouveau genre :");
                        String nouveauGenre = In.readString();
                        c.setGenre(Genre.valueOf(nouveauGenre.toUpperCase()));
                    }

                    System.out.print("Voulez vous changer le nom ? (o/n)");
                    choix = In.readString();
                    if (choix.equals("o")) {
                        System.out.print("Entrez le nouveau nom :");
                        String nouveauNom = In.readString();
                        c.setNom(nouveauNom);
                    }

                    System.out.print("Voulez vous changer le prénom ? (o/n)");
                    choix = In.readString();
                    if (choix.equals("o")) {
                        System.out.print("Entrez le nouveau prénom :");
                        String nouveauPrenom = In.readString();
                        c.setPrenom(nouveauPrenom);
                    }

                    System.out.print("Voulez vous changer la catégorie ? (o/n)");
                    choix = In.readString();
                    if (choix.equals("o")) {
                        System.out.print("Entrez la nouvelle catégorie :");
                        String nouvelleCategorie = In.readString();
                        c.setCategorie(Categorie.valueOf(nouvelleCategorie.toUpperCase()));
                    }

                    System.out.print("Voulez vous changer le temps ? (o/n)");
                    choix = In.readString();
                    if (choix.equals("o")) {
                        System.out.print("Entrez le nouveau temps :");
                        int nouveauTemps = In.readInteger();
                        c.setTemps(LocalTime.ofSecondOfDay(nouveauTemps));
                    }
                    System.out.println();
                    Course.replaceRunner(c.getId(), c);
                    break;
                case 10:
                    try {
                        Course.saveFile();
                        Course.saveJsonFile();
                        Course.saveBinFile();
                    } catch (IOException e) {
                        System.out.println("Une erreur est survenue lors de l'enregistrement des coureurs");
                    }
                    break;
                case 11:
                    System.out.println("Différence de temps entre deux coureurs");
                    int id1, id2;
                    System.out.print("Entrez l'identifiant du premier coureur : ");
                    id1 = In.readInteger();
                    System.out.print("Entrez l'identifiant du deuxième coureur : ");
                    id2 = In.readInteger();
                    int diff = Course.diffTemps(id1, id2);
                    LocalTime l = LocalTime.ofSecondOfDay(diff);
                    System.out.println("La différence de temps est de " + l);
                    break;
                default:
                    System.out.println("Cette commande n'est pas valide");
                    break;
            }
        } while (true);
    }

    /**
     * Méthode pour afficher le menu principal
     */
    public static void showMenu() {
        for (int i = 0; i < OPT.length; i++) {
            System.out.println("[" + (i + 1) + "] " + OPT[i]);
        }
    }

    /**
     * Méthode pour afficher la liste des coureurs
     *
     * @param coureurs la liste des coureurs à afficher
     */
    public static void showArray(ArrayList<Coureur> coureurs) {
        for (Coureur coureur : coureurs) {
            System.out.printf("%d\t\t\t%s\t\t%-15s\t %-15s\t%-10s\t%s\n", coureur.getId(), coureur.getGenre(),
                    coureur.getNom(),
                    coureur.getPrenom(),
                    coureur.getCategorie(), coureur.getTemps());
        }
        System.out.println("\n".repeat(2));
    }
}
