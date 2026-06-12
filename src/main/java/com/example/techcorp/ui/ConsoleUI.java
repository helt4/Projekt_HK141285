package com.example.techcorp.ui;
import com.example.techcorp.domain.*; 
import java.util.Scanner;

public class ConsoleUI {
    private final Scanner scanner = new Scanner(System.in);
    
    public void showTurnHeader(int turn) { 
        System.out.println("\n=== TURA " + turn + " ==="); 
    }
    
    public void showMainMenu() {
        System.out.println("1. Pokaz status firmy (Finanse i Zespol)");
        System.out.println("2. Rozpocznij projekty");
        System.out.println("3. Pracuj (Przejdz do kolejnej tury)");
        System.out.println("4. Gielda Pracy (Zatrudniaj)");
        System.out.println("5. Gielda Projektow (Zlecenia)");
        System.out.println("6. Zwolnij pracownika");
        System.out.println("7. Wyjdz z gry");
    }
    
    public void showHiringMenu() {
        System.out.println("1. Junior (3000)\n2. Mid (7000)\n3. Senior (12000)\n4. PM (10000)\n5. Stazysta (2000)\n6. AI (15000)\n0. Powrot");
    }
    
    public void showProjectMarketMenu() {
        System.out.println("1. Maly Web (Nagroda: 50k)\n2. App Mobilna (Nagroda: 120k, 1 PM)\n3. ERP (Nagroda: 350k, 2 PM)\n0. Powrot");
    }
    
    public int readMenuChoice() { 
        System.out.print("Wybierz: "); 
        if(!scanner.hasNextInt()){scanner.nextLine(); return -1;} 
        int c = scanner.nextInt(); scanner.nextLine(); return c; 
    }
    
    // Kompleksowy widok firmy
    public void showCompanyStatus(Company c) {
        System.out.println("\n=========================================");
        System.out.println("FIRMA: " + c.getName() + " | BUDZET: " + c.getCash() + " PLN");
        System.out.println("=========================================");
        
        System.out.println("AKTUALNY SKLAD ZESPOLU (" + c.getEmployees().size() + " pracownikow):");
        double totalCost = 0;
        for (Workable w : c.getEmployees()) {
            System.out.println(" - " + w.getName() + " (Koszt: " + w.getCost() + ")");
            totalCost += w.getCost();
        }
        System.out.println("   [Laczny koszt przeladowania tury: " + totalCost + " PLN]");
        System.out.println("-----------------------------------------");
        
        System.out.println("AKTYWNE PROJEKTY:");
        if (c.getProjects().isEmpty()) {
            System.out.println(" - Brak projektow! Idz na Gielde Projektow (opcja 5).");
        } else {
            for (Project p : c.getProjects()) {
                System.out.println("- " + p.getName() + " | " + p.getStatus() + " | Postep: " + p.getProgress() + "/" + p.getRequiredWork() + " | PM: " + p.getRequiredPMs() + " | Nagroda: " + p.getReward());
            }
        }
        System.out.println("=========================================\n");
    }

    public void showMessage(String m) { System.out.println(m); }
}
