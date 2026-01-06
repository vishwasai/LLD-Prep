package domain.state;

import domain.Atm;

public class TransactionSelectedState extends AbstractAtmState{

    @Override
    public void processTransaction(Atm atm, long amount) {
        Transaction txn = atm.getTransactionService()
                .execute(atm, amount, null);
        atm.setLastTransaction(txn);
    }
}
