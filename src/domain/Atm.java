package domain;

import Service.AtmService;
import Service.CardService;
import Service.SessionService;
import Service.TransactionService;
import domain.state.AtmState;
import domain.strategy.TransactionStrategy;

import java.util.UUID;

public class Atm {
    String id;
    private String location;
    private boolean isOnline;
    private AtmState currentState;
    private CashDrawer cashDrawer;
    private Session currentSession;
    // Service references for state orchestration
    private CardService cardService;
    private SessionService sessionService;

    public AtmService getAtmService() {
        return atmService;
    }

    private AtmService atmService;

    public TransactionService getTransactionService() {
        return transactionService;
    }

    private TransactionService transactionService;
    private Transaction lastTransaction;

    public AtmState getCurrentState() {
        return currentState;
    }

    public void setCurrentState(AtmState currentState) {
        this.currentState = currentState;
    }

    public TransactionStrategy getTransactionStrategy() {
        return transactionStrategy;
    }

    public void setTransactionStrategy(TransactionStrategy transactionStrategy) {
        this.transactionStrategy = transactionStrategy;
    }
    public void selectTransaction(TransactionType type) {
        currentState.selectTransaction(this,type);
    }

    AtmState currentState;
    TransactionStrategy transactionStrategy;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }
    Atm() {

    }
    public void insertCard() {
        currentState.insertCard();
        autoNext();
    }
    public void autoNext() {
        AtmState next = currentState.next(this);
        if(next!=null) {
            setCurrentState(next);
        }
    }
}
