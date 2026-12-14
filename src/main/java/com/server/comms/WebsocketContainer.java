package com.server.comms;

import com.server.data.RobotConnection;
import jakarta.websocket.DeploymentException;
import jakarta.websocket.OnMessage;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;
import org.glassfish.tyrus.server.Server;
import org.jetbrains.annotations.NotNull;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

public class WebsocketContainer {
    protected static ObjectMapper json;
    private final Server server;

    protected static List<RobotConnection> robots;

    public WebsocketContainer(String hostname, int port) {
        server = new Server(hostname, port, "/", null, WebsocketContainer.Endpoint.class);
        json = new ObjectMapper();
    }

    public void start() {
        try {
            server.start();
        } catch (DeploymentException e) {
            throw new RuntimeException(e);
        }
    }

    public void stop() {
        server.stop();
    }

    @ServerEndpoint(value = "/api")
    public static class Endpoint {
        @OnMessage
        public void onMessage(@NotNull Session session, @NotNull String message) throws Exception {
            for (RobotConnection r : robots) {
                if (r.getSession().equals(session)) {
                    r.onMessage(message);
                    return;
                }
            }
            robots.add(new RobotConnection(Integer.parseInt(message), session));

            /*
            System.out.println(message);
            session.getAsyncRemote().sendText(json.writeValueAsString(new HelloPacket("Hello World!")));
             */
        }
    }
}
