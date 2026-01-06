package domain.strategy;

import domain.Denomination;

import java.util.Map;

public class CheckBalance implements TransactionStrategy{
    @Override
    public void transaction(String sessionId, Map<Denomination, Integer> notes, long amount) {

    }
}
