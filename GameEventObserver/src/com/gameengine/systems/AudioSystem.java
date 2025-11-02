package com.gameengine.systems;

import com.gameengine.core.Observer;

public class AudioSystem implements Observer {
    @Override
    public void onEvent(String eventType, Object data) {
        if ("PLAYER_JUMPED".equals(eventType)) {
            System.out.println(" AudioSystem: jumping sound");
        }
    }
}
