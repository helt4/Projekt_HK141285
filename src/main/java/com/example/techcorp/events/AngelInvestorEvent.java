package com.example.techcorp.events;
import com.example.techcorp.domain.Company;

public class AngelInvestorEvent implements GameEvent {
    @Override 
    public void apply(Company company) {
        System.out.println("\n***************************************************");
        System.out.println("               !!! NOWY INWESTOR !!!               ");
        System.out.println(" Potezny fundusz Venture Capital uwierzyl w Twoja wizje!");
        System.out.println(" Otrzymujesz jednorazowy zastrzyk kapitalu: 500 000 PLN!");
        System.out.println("***************************************************\n");
        company.addCash(500000);
    }
}
