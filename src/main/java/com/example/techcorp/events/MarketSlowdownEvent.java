package com.example.techcorp.events;
import com.example.techcorp.domain.Company;
public class MarketSlowdownEvent implements GameEvent {
    @Override public void apply(Company company) {
        System.out.println("!!! WYDARZENIE: Spowolnienie na rynku! Firma traci 5000 budzetu !!!");
        company.reduceCash(5000);
    }
}
