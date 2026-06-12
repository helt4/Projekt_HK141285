package com.example.techcorp;
import com.example.techcorp.domain.*; import com.example.techcorp.engine.GameEngine; import com.example.techcorp.ui.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        ConsoleUI ui = new ConsoleUI(); 
        boolean playAgain = true;

        while (playAgain) {
            Company company = new Company("Moja Korporacja", 100000);
            Workable ceo = new Developer("CEO (Ty)", 10, 0); 
            company.hire(ceo);
            
            GameEngine engine = new GameEngine(company, ui);
            ui.showMessage("\n=========================================");
            ui.showMessage("Witaj Szefie! Zaczynamy nowa kariere.");
            ui.showMessage("=========================================");
            engine.start();

            // Kiedy engine.start() sie zakonczy, sprawdzamy czy gracz chce restartu
            playAgain = engine.isRestartRequested();
        }
        ui.showMessage("Dziekujemy za gre. Do zobaczenia!");
    }
}
