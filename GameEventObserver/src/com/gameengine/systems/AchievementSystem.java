package com.gameengine.systems;

import com.gameengine.core.Observer;

public class AchievementSystem implements Observer {
    @Override
    public void onEvent(String eventType, Object data) {
        if ("ENEMY_DEFEATED".equals(eventType)) {
            System.out.println(" AchievementSystem: player received the achievement 'first strike'");
        }
    }
}
