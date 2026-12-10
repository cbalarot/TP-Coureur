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

public class Course {
    private static ArrayList<Coureur> coureurs = new ArrayList<>();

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
                    coureurs.size());
            coureurs.add(coureur);
        }
        reader.close();
    }

    public static ArrayList<Coureur> getSortByName() {
        coureurs.sort(Comparator.comparing(Coureur::getNom));
        return coureurs;
    }

    public static ArrayList<Coureur> getSortByNameRev() {
        coureurs.sort((c1, c2) -> c2.getNom().compareTo(c1.getNom()));
        return coureurs;
    }

    public static ArrayList<Coureur> getSortByFirstName() {
        coureurs.sort(Comparator.comparing(Coureur::getPrenom));
        return coureurs;
    }

    public static ArrayList<Coureur> getSortByFirstNameRev() {
        coureurs.sort(Comparator.comparing(Coureur::getPrenom).reversed());
        return coureurs;
    }

    public static ArrayList<Coureur> getSortByRank() {
        coureurs.sort(Comparator.comparing(Coureur::getTemps));
        return coureurs;
    }

    public static ArrayList<Coureur> getSortByRankRev() {
        coureurs.sort(Comparator.comparing(Coureur::getTemps).reversed());
        return coureurs;
    }

    public static void addRunner(Genre genre, String nom, String prenom, Categorie categorie, int temps) {
        Coureur coureur = new Coureur(genre, nom, prenom, categorie, LocalTime.ofSecondOfDay(temps), coureurs.size());
        coureurs.add(coureur);
    }

    public static void saveFile() throws IOException {
        BufferedWriter writer = Files.newBufferedWriter(Path.of("course.txt"));
        for (Coureur coureur : coureurs) {
            writer.write(coureur.getGenre().toString() + "," + coureur.getNom() + "," + coureur.getPrenom() + "," + coureur.getCategorie().toString() + "," + coureur.getTemps().toSecondOfDay());
            writer.newLine();
        }
        writer.close();
    }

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

    public static void saveBinFile() throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("course.bin"));
//        for (Coureur coureur : coureurs) {
//            oos.writeObject(coureur);
//        }
        oos.writeObject(coureurs);
        oos.close();
    }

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
        ois.close();
    }

    public static void removeRunner(int id) {
        coureurs.removeIf(c -> c.getId() == id);
    }

    public static void replaceRunner(int id, Coureur coureur) {
        coureurs.removeIf(c -> c.getId() == id);
        coureurs.add(coureur);
    }

    public static Coureur getRunner(int id) {
        return coureurs.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }
}
