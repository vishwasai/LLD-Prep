package Service;

import domain.Session;
import repository.SessionRepo;

public class SessionService {
    private SessionRepo sessionRepository;

    public SessionService(SessionRepo sessionRepository) {
        this.sessionRepository = sessionRepository;
    }
    public Session startSession(String atmId, String cardId) {
        String accountId = "ACC_001"; // Placeholder

        Session session = new Session(
                "SESSION_" + System.currentTimeMillis(),
                atmId,
                cardId,
                accountId
        );

        return sessionRepository.save(session);
    }
    public Session getSession(String atmId) {
        sessionRepository.findActiveByATM(atmId);
    }
}
