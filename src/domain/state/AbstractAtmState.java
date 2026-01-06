package domain.state;

import domain.Atm;
import domain.TransactionType;
import exception.InvalidAtmOperationException;

public abstract class AbstractAtmState implements AtmState {

    @Override
    public void insertCard() {
        throw new InvalidAtmOperationException("cannot perform this operation");
    }

    @Override
    public void authenticateCard() {
        throw new InvalidAtmOperationException("cannot perform this operation");
    }

    @Override
    public void processTxn() {
        throw new InvalidAtmOperationException("cannot perform this operation");
    }
    @Override
    public AtmState next(Atm atm) {
        throw new InvalidAtmOperationException("cannot perform this operation");
    }

    @Override
    public void selectTransaction(Atm atm, TransactionType type) {
        throw new InvalidAtmOperationException("cannot perform this operation");
    }
}
