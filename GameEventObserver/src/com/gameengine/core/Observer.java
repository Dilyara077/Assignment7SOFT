package com.gameengine.core;

public interface Observer {
    void onEvent(String eventType, Object data);
}
