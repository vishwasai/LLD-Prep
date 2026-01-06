package domain.strategy;

import domain.Denomination;

import java.util.Map;

public interface TransactionStrategy {
    public void transaction(String sessionId, Map<Denomination,Integer> notes, long amount);
}

