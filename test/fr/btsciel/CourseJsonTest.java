package fr.btsciel;

import com.google.gson.JsonArray;
import com.google.gson.JsonParser;

import java.nio.file.Files;
import java.nio.file.Path;

public class CourseJsonTest {
    public static void main(String[] args) throws Exception {
        Course.addRunner(Genre.M, "Test", "Runner", Categorie.values()[0], 3661);
        Course.saveJsonFile();
        JsonArray runners = JsonParser.parseString(Files.readString(Path.of("course.json"))).getAsJsonArray();
        if (runners.size() != 1 || !"01:01:01".equals(runners.get(0).getAsJsonObject().get("temps").getAsString())) {
            throw new AssertionError("Expected a runner with an ISO time of 01:01:01: " + runners);
        }
    }
}