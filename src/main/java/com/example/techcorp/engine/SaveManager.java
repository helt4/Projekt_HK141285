package com.example.techcorp.engine;
import com.example.techcorp.domain.Company;
import java.io.*; import java.util.ArrayList; import java.util.List;

public class SaveManager {
    private static final String FOLDER = "saves";

    public static void saveGame(Company company) {
        File dir = new File(FOLDER);
        if (!dir.exists()) dir.mkdirs(); // Tworzy folder jesli nie istnieje
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FOLDER + "/" + company.getName() + ".dat"))) {
            oos.writeObject(company);
            System.out.println("\n>>> GRA ZOSTALA ZAPISANA POMYSLNIE! (Plik: " + company.getName() + ".dat) <<<\n");
        } catch (IOException e) {
            System.out.println("\n>>> BLAD ZAPISU GRY: " + e.getMessage() + " <<<\n");
        }
    }

    public static Company loadGame(String playerName) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FOLDER + "/" + playerName + ".dat"))) {
            return (Company) ois.readObject();
        } catch (Exception e) {
            System.out.println(">>> BLAD WCZYTYWANIA GRY: " + e.getMessage() + " <<<");
            return null;
        }
    }

    public static List<String> getAvailableSaves() {
        List<String> saves = new ArrayList<>();
        File dir = new File(FOLDER);
        if (dir.exists() && dir.isDirectory()) {
            File[] files = dir.listFiles((d, name) -> name.endsWith(".dat"));
            if (files != null) {
                for (File f : files) saves.add(f.getName().replace(".dat", ""));
            }
        }
        return saves;
    }
}
