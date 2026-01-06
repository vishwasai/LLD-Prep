package domain;

import java.util.UUID;

public class Card {
    private String id;
    private String accountId;
    private boolean isBlocked;
    private String expiry;
    private int pinRetriesLeft;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public boolean isBlocked() {
        return isBlocked;
    }

    public void setBlocked(boolean blocked) {
        isBlocked = blocked;
    }

    public String getExpiry() {
        return expiry;
    }

    public void setExpiry(String expiry) {
        this.expiry = expiry;
    }

    public Card( String accountId, String expiry) {
        this.accountId = accountId;
        this.id = UUID.randomUUID().toString();
        this.expiry = expiry;
        this.isBlocked = false;
        this.pinRetriesLeft = 3;
    }
    public void decrementPinRetries() {
        pinRetriesLeft--;
        if (pinRetriesLeft <= 0) {
            isBlocked = true;
        }
    }

    public void resetPinRetries() {
        pinRetriesLeft = 3;
        isBlocked = false;
    }
}
