package domain.state;

import Service.TransactionService;
import domain.Atm;
import domain.TransactionType;
import domain.strategy.CheckBalance;
import domain.strategy.WithdrawalStrategy;

public class AuthenticatedState extends AbstractAtmState{
    @Override
    public void processTxn(Atm atm, long amount) {
        TransactionService txnService = atm.getTransactionService();


    }
    @Override
    public void selectTransaction(Atm atm, TransactionType type) {
        if (type == TransactionType.CHECK_BALANCE) {
            atm.setTransactionStrategy(new CheckBalance());
        } else if (type == TransactionType.WITHDRAW) {
            atm.setTransactionStrategy(new WithdrawalStrategy());
        }
    }
}
