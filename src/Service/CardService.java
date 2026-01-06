package Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class CardService {
    // create a concurrency
    Map<String, ReentrantLock> lockMap = new ConcurrentHashMap<>();
    private ReentrantLock lockCard(String accountId) {
        ReentrantLock lock = lockMap.computeIfAbsent(accountId,k-> new ReentrantLock());
        lock.lock();
        try{
            return accountRepository.findById(accountId).orElseThrow();
        }
        finally {
            lock.unlock();
        }
    }
}
