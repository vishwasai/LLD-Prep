package domain.state;

import Service.CardService;
import Service.SessionService;
import domain.Atm;
import domain.State;
import repository.ATMRepo;

public class IdleState extends AbstractAtmState{

    @Override
    public void insertCard(String cardId, Atm atm) {
        System.out.println("[IdleState] insertCard: " + cardId);
        // TODO: CardService.validateCard(cardId)
        CardService cardService = atm.getCardService();
        if (cardService != null) {
            // boolean valid = cardService.validateCard(cardId);
            System.out.println("[CardService] validate card and cache details");
        }
        SessionService sessionService = atm.getSessionService();
        if (sessionService != null) {
            System.out.println("[SessionService] start session");
            atm.setCurrentSession(sessionService.startSession(atm.getId(), cardId));
        }
    }

    @Override
    public AtmState next(Atm atm) {
        return new CardInsertedState();
    }
}
