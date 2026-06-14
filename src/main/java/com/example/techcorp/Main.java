package com.example.techcorp;
import com.example.techcorp.domain.*; import com.example.techcorp.engine.*; import com.example.techcorp.ui.ConsoleUI;
import java.util.List; import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsoleUI ui = new ConsoleUI();
        boolean appRunning = true;

        while (appRunning) {
            System.out.println("\n=========================================");
            System.out.println("           TECHCORP CEO TYCOON           ");
            System.out.println("=========================================");
            System.out.println("1. Nowa Gra");
            System.out.println("2. Wczytaj Gre");
            System.out.println("3. Wyjscie");
            System.out.print("\nWybierz opcje: ");
            
            String choice = scanner.nextLine();
            Company company = null;

            if ("1".equals(choice)) {
                System.out.print("\nPodaj nazwe swojej firmy (to bedzie Twoja nazwa zapisu): ");
                String name = scanner.nextLine();
                if (name == null || name.trim().isEmpty()) name = "BezimiennaFirma";
                company = new Company(name, 100000);
                company.hire(new Developer("CEO (" + name + ")", 10, 0));
                
            } else if ("2".equals(choice)) {
                List<String> saves = SaveManager.getAvailableSaves();
                if (saves.isEmpty()) {
                    System.out.println("\n>>> Brak zapisanych gier! Zaloz nowa firme. <<<");
                    continue;
                }
                System.out.println("\n--- DOSTEPNE ZAPISY ---");
                for (int i = 0; i < saves.size(); i++) {
                    System.out.println((i + 1) + ". " + saves.get(i));
                }
                System.out.print("Wybierz numer profilu ktory chcesz wczytac: ");
                try {
                    int saveChoice = Integer.parseInt(scanner.nextLine());
                    if (saveChoice > 0 && saveChoice <= saves.size()) {
                        company = SaveManager.loadGame(saves.get(saveChoice - 1));
                        if (company != null) System.out.println("\n>>> WCZYTANO GRE POMYSLNIE! Witaj z powrotem! <<<");
                    } else {
                        System.out.println("\n>>> Nieprawidlowy numer. <<<"); continue;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("\n>>> To nie jest liczba! <<<"); continue;
                }
                
            } else if ("3".equals(choice)) {
                System.out.println("\nDo zobaczenia, Szefie!");
                appRunning = false;
                continue;
            } else {
                System.out.println("\n>>> Nieznana opcja. Sprobuj ponownie. <<<");
                continue;
            }

            // Jesli udalo sie stworzyc lub wczytac firme, odpalamy silnik gry!
            if (company != null) {
                GameEngine engine = new GameEngine(company, ui);
                engine.start();
            }
        }
    }
}
