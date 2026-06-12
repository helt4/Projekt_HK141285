package com.example.techcorp.events;
import com.example.techcorp.domain.Company;
public class InvestorFundingEvent implements GameEvent {
    @Override public void apply(Company company) {
        System.out.println("\n*** DOBRA WIADOMOSC! Inwestor zachwycony! Otrzymujesz 25000. ***");
        company.addCash(25000);
    }
}
