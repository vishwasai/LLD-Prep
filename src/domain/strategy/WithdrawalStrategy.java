package domain.strategy;

import Service.AtmService;
import Service.CardService;
import Service.TransactionService;
import domain.Atm;
import domain.Denomination;

import java.util.Map;

public class WithdrawalStrategy implements TransactionStrategy{
    @Override
    public void transaction(String sessionId, Map<Denomination, Integer> notes, long amount, Atm atm) {
        CardService cardService = atm.get();
        AtmService atmService = atm.getAtmService();
        Account account = cardService.lockCard(sessionId);
        Atm atmCash = atmService.lockA("ATM_001");

        if (account.getBalance() < amount)
            throw new InsufficientBalanceException();

        Map<Denomination, Integer> dispensedNotes =
                noteCalculator.calculate(amount, atmCash.getAvailableNotes());

        if (dispensedNotes == null)
            throw new CannotDispenseAmountException();

        account.debit(amount);
        atmCash.dispense(dispensedNotes);

        transaction.setDispensedNotes(dispensedNotes);
        transaction.setStatus(TransactionStatus.SUCCESS);

        transactionRepository.save(transaction);
        return transaction;
    }
}
