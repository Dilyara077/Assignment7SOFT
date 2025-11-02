package com.gameengine.engine;

import com.gameengine.core.Observer;
import com.gameengine.core.Subject;
import java.util.*;

public class GameEventManager implements Subject {

    private final Map<String, List<Observer>> observers = new HashMap<>();

    @Override
    public void addObserver(Observer observer) {
        observers.computeIfAbsent("ALL", k -> new ArrayList<>()).add(observer);
    }

    public void addObserver(String eventType, Observer observer) {
        observers.computeIfAbsent(eventType, k -> new ArrayList<>()).add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.values().forEach(list -> list.remove(observer));
    }

    @Override
    public void notifyObservers(String eventType, Object data) {
        List<Observer> specific = observers.get(eventType);
        if (specific != null) {
            for (Observer observer : specific) {
                observer.onEvent(eventType, data);
            }
        }
        List<Observer> general = observers.get("ALL");
        if (general != null) {
            for (Observer observer : general) {
                observer.onEvent(eventType, data);
            }
        }
    }

    public void triggerEvent(String eventType, Object data) {
        notifyObservers(eventType, data);
    }
}
