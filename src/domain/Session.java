package domain;

public class Session {
    public String getId() {
        return id;
    }

    public String getAtmId() {
        return atmId;
    }

    public String getCardId() {
        return cardId;
    }

    public String getAccountId() {
        return accountId;
    }

    private String id;
    private String atmId;
    private String cardId;
    private String accountId;
    private long startTime;
    private long endTime;

    public boolean isActive() {
        return isActive;
    }

    private boolean isActive;
    private String currentTransactionId;
    private long amount;

    public Session(String id, String atmId, String cardId, String accountId) {
        this.id = id;
        this.atmId = atmId;
        this.cardId = cardId;
        this.accountId = accountId;
        this.startTime = System.currentTimeMillis();
        this.isActive = true;
    }
}
