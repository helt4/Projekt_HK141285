package com.example.techcorp.ui;
import com.example.techcorp.domain.*; import java.util.Scanner;

public class ConsoleUI {
    private final Scanner scanner = new Scanner(System.in);
    public void showTurnHeader(int turn) { System.out.println("\n=== TURA (MIESIAC) " + turn + " ==="); }
    public void showMainMenu() {
        System.out.println("1. Pokaz status firmy"); System.out.println("2. Rozpocznij projekty");
        System.out.println("3. Pracuj (Przejdz do kolejnej tury)"); System.out.println("4. Gielda Pracy (Zatrudniaj)");
        System.out.println("5. Gielda Projektow (Zlecenia)"); System.out.println("6. Zwolnij pracownika");
        System.out.println("7. ZAPISZ GRE"); System.out.println("8. Wyjdz do Menu Glownego");
    }
    public void showHiringMenu() { System.out.println("1. Junior (3000)\n2. Mid (7000)\n3. Senior (12000)\n4. PM (10000)\n5. Stazysta (2000)\n6. AI (15000)\n0. Powrot"); }
    
    public void showProjectMarketMenu() { 
        System.out.println("--- GIELDA PROJEKTOW ---");
        System.out.println("1. Maly Web        (Praca: 30, PM: 0, Nagroda: 50k)"); 
        System.out.println("2. App Mobilna     (Praca: 70, PM: 1, Nagroda: 120k)"); 
        System.out.println("3. Sklep E-commerce(Praca: 100, PM: 1, Nagroda: 200k) [NOWOSC]");
        System.out.println("4. System ERP      (Praca: 160, PM: 2, Nagroda: 350k)"); 
        System.out.println("5. AI dla Finansow (Praca: 300, PM: 3, Nagroda: 1 mln) [BOSS]");
        System.out.println("0. Powrot"); 
    }
    
    public int readMenuChoice() { System.out.print("Wybierz: "); if(!scanner.hasNextInt()){scanner.nextLine(); return -1;} int c = scanner.nextInt(); scanner.nextLine(); return c; }
    public void showCompanyStatus(Company c) {
        System.out.println("\n=========================================");
        System.out.println("FIRMA: " + c.getName() + " | BUDZET: " + c.getCash() + " PLN | CEL: 1 000 000 PLN");
        System.out.println("=========================================");
        System.out.println("ZESPOL:");
        double totalCost = 0;
        for (Workable w : c.getEmployees()) { System.out.println(" - " + w.getName() + " (Koszt: " + w.getCost() + ")"); totalCost += w.getCost(); }
        System.out.println("   [KOSZT TURY: " + totalCost + " PLN]");
        System.out.println("-----------------------------------------");
        System.out.println("PROJEKTY:");
        if (c.getProjects().isEmpty()) System.out.println(" - Brak! Wez nowe zlecenie!");
        else for (Project p : c.getProjects()) System.out.println("- " + p.getName() + " | " + p.getStatus() + " | Postep: " + p.getProgress() + "/" + p.getRequiredWork() + " | PM: " + p.getRequiredPMs() + " | Płaci: " + p.getReward());
        System.out.println("=========================================\n");
    }
    public void showMessage(String m) { System.out.println(m); }
}
