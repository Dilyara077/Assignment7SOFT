package com.gameengine.app;

import com.gameengine.engine.GameEventManager;
import com.gameengine.systems.*;
import com.gameengine.core.Observer;

public class GameEngineDemo {
    public static void main(String[] args) {
        GameEventManager eventManager = new GameEventManager();


        Observer render = new RenderingSystem();
        Observer audio = new AudioSystem();
        Observer achievements = new AchievementSystem();


        eventManager.addObserver("PLAYER_MOVED", render);
        eventManager.addObserver("PLAYER_JUMPED", audio);
        eventManager.addObserver("ENEMY_DEFEATED", achievements);


        eventManager.triggerEvent("PLAYER_MOVED", "x=100, y=200");
        eventManager.triggerEvent("PLAYER_JUMPED", null);
        eventManager.triggerEvent("ENEMY_DEFEATED", null);
    }
}
