package controller;

import Service.AtmService;
import domain.Atm;
import repository.ATMRepo;

public class CardContoller {
    private AtmService atmService;
    public CardContoller(AtmService atmService) {
        this.atmService = atmService;
    }
    public void insertCard(String atmId, String cardId) {
        Atm atm = atmService.getAtmById(atmId);
        if(atm==null) return;
        atm.insertCard();
    }
}
