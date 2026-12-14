package com.server.data;

import jakarta.websocket.Session;
import lombok.Getter;

public class RobotConnection {
    private final int id;
    @Getter
    private final Session session;

    public RobotConnection(int id, Session session) {
        this.id = id;
        this.session = session;
    }

    public void onMessage(String msg) {
        // do something
    }
}
