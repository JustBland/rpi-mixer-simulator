/**
 * <p>
 * {@code SimpleServer} is a test file implementing WebSockets. This is
 * intended to encourage WebSocket use and familiarize myself with the concept.
 * </p>
 */
package server;

import java.net.*;
import java.nio.ByteBuffer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.*;
import mixer.SimulatedMixer;
import server.messages.*;

import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;
import org.java_websocket.WebSocket;

public class SimpleServer extends WebSocketServer {
    SimulatedMixer mixer = new SimulatedMixer(8);
    ObjectMapper mapper = new ObjectMapper();
    JsonNode root;

    public SimpleServer(InetSocketAddress address) {
        super(address);
    }

    @Override
    public void onOpen(WebSocket conn, ClientHandshake handshake) {
        InitialStateMessage initialState = new InitialStateMessage(mixer.getState());

        try { this.root = mapper.readTree( mapper.writeValueAsString(initialState)); }
        catch (JsonProcessingException e) { throw new RuntimeException(e); }

        // This method sends a message to the new client
        conn.send("Welcome to the server!");
        conn.send(root.asText());

        // This method sends a message to all clients connected
        broadcast("new connection: " + handshake.getResourceDescriptor());
        System.out.println("new connection to " + conn.getRemoteSocketAddress());
    }

    @Override
    public void onClose(WebSocket conn, int code, String reason, boolean remote) {
        System.out.println("closed " + conn.getRemoteSocketAddress()
                + " with exit code " + code + " additional info: " + reason);
    }

    @Override
    public void onMessage(WebSocket conn, String message) {
        try {
            System.out.println("received message from "
                    + conn.getRemoteSocketAddress() + ": " + message);
        } catch (NullPointerException e) { throw new RuntimeException(e); }
    }

    @Override
    public void onMessage( WebSocket conn, ByteBuffer message ) {
        System.out.println("received ByteBuffer from "
                + conn.getRemoteSocketAddress());
    }

    @Override
    public void onError(WebSocket conn, Exception ex) {
        System.err.println("an error occurred on connection "
                + conn.getRemoteSocketAddress()  + ":" + ex);
    }

    @Override
    public void onStart() {
        System.out.println("server started successfully at "
                + getAddress());
    }


    public static void main(String[] args) {
        int port = 80;

        WebSocketServer server = new SimpleServer(
                new InetSocketAddress("0.0.0.0", port));
        server.start();
    }
}
