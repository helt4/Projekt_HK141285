package com.example.techcorp.engine;
import com.example.techcorp.domain.*; import com.example.techcorp.ui.ConsoleUI; import com.example.techcorp.events.*; import java.util.Random;

public class GameEngine {
    private Company company; private ConsoleUI ui; 
    private boolean running = true; private int turn = 1; 
    private Random random = new Random();
    private boolean restartRequested = false;

    public GameEngine(Company c, ConsoleUI u) { this.company = c; this.ui = u; }
    public boolean isRestartRequested() { return restartRequested; }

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
            case 7: running = false; return false; 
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
        if(w!=null && company.getCash()>=w.getCost()){ 
            company.hire(w); 
            company.getProjects().forEach(p->{if(!p.isFinished()) p.addWorker(w);}); 
            ui.showMessage("Zatrudniono: " + w.getName()); 
        } else if(w!=null) ui.showMessage("Brak srodkow!"); 
    }

    private void fireMenu() {
        if (company.getEmployees().size() <= 1) {
            ui.showMessage("Jesteś tylko Ty (CEO). Nie możesz zwolnić samego siebie!"); return;
        }
        ui.showMessage("--- KOGO CHCESZ ZWOLNIC? ---");
        for (int i = 1; i < company.getEmployees().size(); i++) {
            Workable w = company.getEmployees().get(i);
            ui.showMessage(i + ". " + w.getName() + " (Oszczędzasz: " + w.getCost() + ")");
        }
        ui.showMessage("Podaj numer pracownika (0 aby anulowac): ");
        int choice = ui.readMenuChoice();
        if (choice > 0 && choice < company.getEmployees().size()) {
            Workable fired = company.getEmployees().remove(choice);
            company.getProjects().forEach(p -> p.removeWorker(fired));
            ui.showMessage("Zwolniono: " + fired.getName() + ". Ulga dla budżetu: " + fired.getCost());
        } else if (choice != 0) {
            ui.showMessage("Nieprawidłowy numer.");
        }
    }

    private void projectMarket() { 
        ui.showProjectMarketMenu(); int c = ui.readMenuChoice(); 
        Project p = switch(c){ 
            case 1->new Project("Maly Web",30,0,50000); case 2->new Project("App Mobilna",70,1,120000); 
            case 3->new Project("System ERP",160,2,350000); default->null; 
        }; 
        if(p!=null){ 
            company.getEmployees().forEach(p::addWorker); company.addProject(p); 
            ui.showMessage("Zlecenie przyjete!"); 
        } 
    }

    private void startProjects() { 
        int started = 0;
        for (Project p : company.getProjects()) {
            if (p.getStatus() == ProjectStatus.PLANNED) {
                if (p.canStart()) { p.start(); ui.showMessage(">>> Wystartowano projekt: "+p.getName()); started++; }
                else ui.showMessage(">>> Blad: "+p.getName()+" wymaga "+p.getRequiredPMs()+" PM-ów!");
            }
        }
        if (started == 0) ui.showMessage("Brak gotowych projektow do wystartowania.");
    }

    private boolean workOnProjects() { 
        boolean anyActive = false;
        for (Project p : company.getProjects()) {
            if (p.getStatus() == ProjectStatus.IN_PROGRESS) { p.workOneTurn(); anyActive = true; }
        }
        if (anyActive) {
            ui.showMessage("Zespol przepracowal 1 miesiac."); return true; 
        } else {
            ui.showMessage(">>> BLAD: Nie masz zadnych projektow W TOKU!");
            ui.showMessage(">>> Nie pobrano oplat. Wez nowe zlecenie (Opcja 5) i wystartuj je (Opcja 2).");
            return false; 
        }
    }

    private void advanceTurn() { 
        for(Project p:company.getProjects()){ 
            if(p.isFinished() && !p.isRewardClaimed()){ 
                ui.showMessage("\n$$$ WYPLATA ZA " + p.getName().toUpperCase() + ": " + p.getReward() + " $$$"); 
                company.addCash(p.getReward()); p.claimReward(); 
            } 
        } 
        
        boolean allFinished = company.getProjects().stream().allMatch(Project::isFinished);
        if (allFinished && company.getProjects().size() > 0) {
            ui.showMessage("\n!!! UWAGA !!! Twoj zespol nie ma co robic i bedzie generowal same koszty!");
            ui.showMessage("!!! Natychmiast wez nowe zlecenie na Gieldzie (Opcja 5) !!!\n");
        }

        double costs = company.getEmployees().stream().mapToDouble(Workable::getCost).sum(); 
        company.reduceCash(costs); ui.showMessage("Koszty zespolu (Pensje): "+costs); 
        
        // --- SEKCJA ZDARZEŃ LOSOWYCH ---
        double roll = random.nextDouble(); // Losujemy liczbe od 0.0 do 1.0
        
        if (roll < 0.15) {
            // Szansa 15% (od 0.0 do 0.149...)
            new MarketSlowdownEvent().apply(company); 
        } else if (roll > 0.90) {
            // Szansa 10% (od 0.901... do 1.0)
            new InvestorFundingEvent().apply(company);
        }
        // -------------------------------
        if(company.getCash()<-30000){
            ui.showMessage("\n*** BANKRUCTWO! KOMORNIK ZAJAL SERWERY! ***"); 
            ui.showMessage("Czy chcesz zaczac zabawe od nowa? (1 - Tak, 0 - Nie)");
            int restart = ui.readMenuChoice();
            if (restart == 1) restartRequested = true;
            running = false;
        } else turn++; 
    }
}
