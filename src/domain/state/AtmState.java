package domain.state;

import domain.Atm;
import domain.TransactionType;

public interface AtmState {
    public void insertCard();
    public void authenticateCard();
    public void processTxn();
    public AtmState next(Atm atm);
    public void selectTransaction(Atm atm,TransactionType type);
}
