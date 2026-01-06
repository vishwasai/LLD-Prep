package controller;

import Service.AtmService;
import Service.SessionService;
import Service.TransactionService;
import domain.Atm;
import domain.Session;
import domain.TransactionType;

public class TransactionController {
    SessionService sessionService;
    AtmService atmService;
    private TransactionService transactionService; // kept for future direct access if needed

    public TransactionController(SessionService sessionService, AtmService atmService) {
        this.sessionService = sessionService;
        this.atmService = atmService;
    }
    public long showBalance(String sessionId) {
        Session session = sessionService.getSession(sessionId);
        if(session!=null) {
            Atm atm = atmService.getAtmById(session.getAtmId());
            atm.selectTransaction(TransactionType.CHECK_BALANCE);
            atm.processTransaction(atm);
        }
    }
    public long withdrawAmount(String sessionId, String atmId) {
        Session session = sessionService.getSession(sessionId);
        if(session!=null) {
            Atm atm = atmService.getAtmById(session.getAtmId());
            atm.selectTransaction(TransactionType.WITHDRAW);
            atm.processTransaction(atm);
        }
    }
}
