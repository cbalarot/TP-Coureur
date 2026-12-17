package fr.btsciel;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializer;

import java.io.*;
import java.lang.reflect.Array;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Classe représentant une course, contenant une liste de coureurs et des méthodes pour gérer cette liste
 */
public class Course {
    private static ArrayList<Coureur> coureurs = new ArrayList<>();
    private static int nextId = 0;

    /**
     * Méthode pour charger les données de la course à partir d'un fichier texte
     * @throws IOException Exception si une erreur survient lors de la lecture du fichier
     */
    public static void loadFile() throws IOException {
        BufferedReader reader = Files.newBufferedReader(Paths.get("course.txt"));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] fields = line.split(",");
            if (fields.length != 5)
                continue;
            Coureur coureur = new Coureur(Genre.valueOf(fields[0].trim()), fields[1].trim(),
                    fields[2].trim(),
                    Categorie.valueOf(fields[3].trim()), LocalTime.ofSecondOfDay(Integer.parseInt(fields[4].trim())),
                    nextId++);
            coureurs.add(coureur);
        }
        reader.close();
    }

    /**
     * Méthode pour obtenir la liste des coureurs triée par nom
     * @return la liste des coureurs triée par nom
     */
    public static ArrayList<Coureur> getSortByName() {
        coureurs.sort(Comparator.comparing(Coureur::getNom));
        return coureurs;
    }

    /**
     * Méthode pour obtenir la liste des coureurs triée par nom en ordre décroissant
     * @return la liste des coureurs triée par nom en ordre décroissant
     */
    public static ArrayList<Coureur> getSortByNameRev() {
        coureurs.sort((c1, c2) -> c2.getNom().compareTo(c1.getNom()));
        return coureurs;
    }

    /**
     * Méthode pour obtenir la liste des coureurs triée par prénom
     * @return la liste des coureurs triée par prénom
     */
    public static ArrayList<Coureur> getSortByFirstName() {
        coureurs.sort(Comparator.comparing(Coureur::getPrenom));
        return coureurs;
    }

    /**
     * Méthode pour obtenir la liste des coureurs triée par prénom en ordre décroissant
     * @return la liste des coureurs triée par prénom en ordre décroissant
     */
    public static ArrayList<Coureur> getSortByFirstNameRev() {
        coureurs.sort(Comparator.comparing(Coureur::getPrenom).reversed());
        return coureurs;
    }

    /**
     * Méthode pour obtenir la liste des coureurs triée par classement (temps)
     * @return la liste des coureurs triée par classement (temps)
     */
    public static ArrayList<Coureur> getSortByRank() {
        coureurs.sort(Comparator.comparing(Coureur::getTemps));
        return coureurs;
    }

    /**
     * Méthode pour obtenir la liste des coureurs triée par classement (temps) en ordre décroissant
     * @return la liste des coureurs triée par classement (temps) en ordre décroissant
     */
    public static ArrayList<Coureur> getSortByRankRev() {
        coureurs.sort(Comparator.comparing(Coureur::getTemps).reversed());
        return coureurs;
    }

    /**
     * Méthode pour ajouter un coureur à la liste des coureurs
     * @param genre le genre du coureur
     * @param nom le nom du coureur
     * @param prenom le prénom du coureur
     * @param categorie la catégorie du coureur
     * @param temps le temps du coureur en secondes
     */
    public static void addRunner(Genre genre, String nom, String prenom, Categorie categorie, int temps) {
        Coureur coureur = new Coureur(genre, nom, prenom, categorie, LocalTime.ofSecondOfDay(temps), nextId++);
        coureurs.add(coureur);
    }

    /**
     * Méthode pour sauvegarder la liste des coureurs dans un fichier texte
     * @throws IOException Exception si une erreur survient lors de l'écriture du fichier
     */
    public static void saveFile() throws IOException {
        BufferedWriter writer = Files.newBufferedWriter(Path.of("course.txt"));
        for (Coureur coureur : coureurs) {
            writer.write(coureur.getGenre().toString() + "," + coureur.getNom() + "," + coureur.getPrenom() + "," + coureur.getCategorie().toString() + "," + coureur.getTemps().toSecondOfDay());
            writer.newLine();
        }
        writer.close();
    }

    /**
     * Méthode pour sauvegarder la liste des coureurs dans un fichier JSON
     * @throws IOException Exception si une erreur survient lors de l'écriture du fichier
     */
    public static void saveJsonFile() throws IOException {
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(LocalTime.class,
                        (JsonSerializer<LocalTime>) (time, type, context) -> new JsonPrimitive(time.toString()))
                .create();
        String json = gson.toJson(coureurs);
        BufferedWriter writer = Files.newBufferedWriter(Path.of("course.json"));
        writer.write(json);
        writer.close();
    }

    /**
     * Méthode pour charger la liste des coureurs à partir d'un fichier JSON
     * @throws IOException Exception si une erreur survient lors de la lecture du fichier
     */
    public static void saveBinFile() throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("course.bin"));
//        for (Coureur coureur : coureurs) {
//            oos.writeObject(coureur);
//        }
        oos.writeObject(coureurs);
        oos.close();
    }

    /**
     * Méthode pour charger la liste des coureurs à partir d'un fichier binaire
     * @throws IOException Exception si une erreur survient lors de la lecture du fichier
     * @throws ClassNotFoundException Exception si la classe Coureur n'est pas trouvée lors du parsing
     */
    public static void loadBinFile() throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("course.bin"));
//        while (true) {
//            Coureur coureur = (Coureur) ois.readObject();
//            if (coureur == null) {
//                break;
//            }
//            coureurs.add(coureur);
//        }
        coureurs = (ArrayList<Coureur>) ois.readObject();
        nextId = coureurs.stream().mapToInt(Coureur::getId).max().orElse(-1) + 1; // recup le plus gros id deja dans
        // le bin puis ajoute 1 pour preparer le prichain
        ois.close();
    }

    /**
     * Méthode pour supprimer un coureur de la liste des coureurs
     * @param id l'identifiant du coureur à supprimer
     */
    public static void removeRunner(int id) {
        coureurs.removeIf(c -> c.getId() == id);
    }

    /**
     * Méthode pour remplacer un coureur dans la liste des coureurs
     * @param id l'identifiant du coureur à remplacer
     * @param coureur le nouveau coureur
     */
    public static void replaceRunner(int id, Coureur coureur) {
        coureurs.removeIf(c -> c.getId() == id);
        coureurs.add(coureur);
    }

    /**
     * Méthode pour obtenir un coureur à partir de son identifiant
     * @param id l'identifiant du coureur
     * @return le coureur correspondant à l'identifiant, ou null si aucun coureur n'a cet identifiant
     */
    public static Coureur getRunner(int id) {
        return coureurs.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }

    /**
     * Méthode pour calculer la différence de temps entre deux coureurs
     * @param id1 l'identifiant du premier coureur
     * @param id2 l'identifiant du deuxième coureur
     * @return la différence de temps en secondes entre les deux coureurs
     */
    public static int diffTemps(int id1, int id2) {
        Coureur c1 = getRunner(id1);
        Coureur c2 = getRunner(id2);
        return c1.getTemps().toSecondOfDay() - c2.getTemps().toSecondOfDay();
    }
}
