package Exile.service.event.impl;

import Exile.service.event.Event;
import Exile.service.event.EventManager;

public class KeyEvent extends Event {

    private final int key;

    public KeyEvent(int key) {
        this.key = key;
    }

    public int getKey() {
        return key;
    }

}
