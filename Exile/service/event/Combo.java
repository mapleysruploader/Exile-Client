package Exile.service.event;

import Exile.Client;
import Exile.service.event.impl.AttackPlayerEvent;

public class Combo {
    public int combo;
    @EventTarget
    public void onHit(AttackPlayerEvent e) {
        if(Client.getInstance().isOnMinemen) {
            Client.getInstance().getDiscordRP().update("Playing Minemen Club", "Session hits: " + combo);

        }
        combo += 1;
    }

}