package com.gameengine.systems;

import com.gameengine.core.Observer;

public class RenderingSystem implements Observer {
    @Override
    public void onEvent(String eventType, Object data) {
        if ("PLAYER_MOVED".equals(eventType)) {
            System.out.println("RenderingSystem: update position of player  " + data);
        }
    }
}
