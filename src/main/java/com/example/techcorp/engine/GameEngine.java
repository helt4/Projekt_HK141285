package com.example.techcorp.engine;
import com.example.techcorp.domain.*; import com.example.techcorp.ui.ConsoleUI; import com.example.techcorp.events.*; import java.util.Random;

public class GameEngine {
    private Company company; private ConsoleUI ui; 
    private boolean running = true; private int turn = 1; 
    private Random random = new Random();

    public GameEngine(Company c, ConsoleUI u) { this.company = c; this.ui = u; }

    public void start() { 
        while(running) { 
            ui.showTurnHeader(turn); ui.showCompanyStatus(company); ui.showMainMenu(); 
            int choice = ui.readMenuChoice(); 
            boolean turnUsed = handleChoice(choice); 
            if(running && turnUsed) advanceTurn(); 
        } 
    }

    private boolean handleChoice(int c) { 
        switch(c){ 
            case 1: ui.showCompanyStatus(company); return false; 
            case 2: startProjects(); return false; 
            case 3: return workOnProjects(); 
            case 4: hireMenu(); return false; 
            case 5: projectMarket(); return false; 
            case 6: fireMenu(); return false;
            case 7: SaveManager.saveGame(company); return false; 
            case 8: running = false; return false; 
            default: ui.showMessage("Nieznana opcja."); return false;
        } 
    }

    private void hireMenu() { 
        ui.showHiringMenu(); int c = ui.readMenuChoice(); 
        Workable w = switch(c){ 
            case 1->new Developer("Junior Dev",4,3000); case 2->new Developer("Mid Dev",8,7000); 
            case 3->new Developer("Senior Dev",13,12000); case 4->new ProjectManager("Manager",3,10000); 
            case 5->new Intern("Stażysta",2,2000); case 6->new AIAssistant("AI-Bot",15000); default->null; 
        }; 
        if(w!=null && company.getCash()>=w.getCost()){ company.hire(w); company.getProjects().forEach(p->{if(!p.isFinished()) p.addWorker(w);}); ui.showMessage("Zatrudniono: " + w.getName()); } else if(w!=null) ui.showMessage("Brak srodkow!"); 
    }
    
    private void fireMenu() {
        if (company.getEmployees().size() <= 1) { ui.showMessage("Nie możesz zwolnić samego siebie!"); return; }
        ui.showMessage("--- KOGO CHCESZ ZWOLNIC? ---");
        for (int i = 1; i < company.getEmployees().size(); i++) ui.showMessage(i + ". " + company.getEmployees().get(i).getName());
        ui.showMessage("Wybierz (0 = anuluj): "); int c = ui.readMenuChoice();
        if (c > 0 && c < company.getEmployees().size()) { Workable fired = company.getEmployees().remove(c); company.getProjects().forEach(p -> p.removeWorker(fired)); ui.showMessage("Zwolniono: " + fired.getName()); }
    }
    
    private void projectMarket() { 
        ui.showProjectMarketMenu(); int c = ui.readMenuChoice(); 
        Project p = switch(c){ 
            case 1->new Project("Maly Web",30,0,50000); 
            case 2->new Project("App Mobilna",70,1,120000); 
            case 3->new Project("Sklep E-commerce",100,1,200000); 
            case 4->new Project("System ERP",160,2,350000); 
            case 5->new Project("AI dla Sektora Finansowego",300,3,1000000); 
            default->null; 
        }; 
        if(p!=null){ company.getEmployees().forEach(p::addWorker); company.addProject(p); ui.showMessage("Zlecenie przyjete: " + p.getName()); } 
    }
    
    private void startProjects() { 
        int started = 0;
        for (Project p : company.getProjects()) { if (p.getStatus() == ProjectStatus.PLANNED) { if (p.canStart()) { p.start(); ui.showMessage("Start: "+p.getName()); started++; } else ui.showMessage("Blad: "+p.getName()+" wymaga "+p.getRequiredPMs()+" PM!"); } }
        if (started == 0) ui.showMessage("Brak projektow do wystartowania.");
    }
    
    private boolean workOnProjects() { 
        boolean anyActive = false;
        for (Project p : company.getProjects()) if (p.getStatus() == ProjectStatus.IN_PROGRESS) { p.workOneTurn(); anyActive = true; }
        if (anyActive) { ui.showMessage("Zespol pracowal 1 miesiac."); return true; } 
        else { ui.showMessage(">>> BLAD: Brak projektow W TOKU! Tura nie mija."); return false; }
    }
    
    private void advanceTurn() { 
        for(Project p:company.getProjects()){ if(p.isFinished() && !p.isRewardClaimed()){ ui.showMessage("\n$$$ WYPLATA ZA " + p.getName() + ": " + p.getReward() + " $$$"); company.addCash(p.getReward()); p.claimReward(); } } 
        double costs = company.getEmployees().stream().mapToDouble(Workable::getCost).sum(); 
        company.reduceCash(costs); ui.showMessage("Koszty zespolu: "+costs); 
        
        // --- SEKCJA ZDARZEŃ LOSOWYCH ---
        double roll = random.nextDouble(); 
        
        if (roll < 0.15) {
            // Szansa 15% (liczby od 0.0 do 0.149...)
            new MarketSlowdownEvent().apply(company); 
        } else if (roll > 0.99) {
            // Szansa 1% (liczby od 0.99 do 1.0) - Złoty Inwestor!
            new AngelInvestorEvent().apply(company);
        } else if (roll > 0.90) {
            // Szansa 9% (liczby od 0.90 do 0.989...) - Zwykły inwestor
            new InvestorFundingEvent().apply(company);
        }
        // -------------------------------
        
        // --- WARUNKI KONCA GRY ---
        if (company.getCash() >= 1000000) {
            ui.showMessage("\n***************************************************");
            ui.showMessage("               Z W Y C I E S T W O !               ");
            ui.showMessage("   GRATULACJE! OSIAGNALES STATUS MILIONERA!        ");
            ui.showMessage("   Zbudowales potezne imperium IT w " + turn + " miesiecy!");
            ui.showMessage("***************************************************\n");
            ui.showMessage("Koniec gry. Wracasz do Menu Glownego.");
            running = false;
        } else if (company.getCash() < -30000) {
            ui.showMessage("\n*** BANKRUCTWO! KOMORNIK ZAJAL SERWERY! ***"); 
            ui.showMessage("Koniec gry. Przetrwales " + turn + " miesiecy. Wracasz do Menu Glownego.");
            running = false; 
        } else {
            turn++; 
        }
    }
}
