package repository;

import domain.Session;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class SessionRepo {
    private Map<String, Session> sessionStore = new ConcurrentHashMap<>();
    public Session save(Session session) {
        sessionStore.put(session.getId(),session);
        return session;
    }
    public Optional<Session> findActiveByATM(String atmId) {
        return sessionStore.values().stream().
                filter(s -> atmId.equals(s.getAtmId())).
                filter(Session::isActive).findFirst();


    }
}
