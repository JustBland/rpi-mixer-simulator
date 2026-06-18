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

    public SimpleServer(InetSocketAddress address) {
        super(address);
    }

    @Override
    public void onOpen(WebSocket conn, ClientHandshake handshake) {
        try {
		InitialStateMessage initialState = 
			new InitialStateMessage(mixer.getState());

        	String json = mapper.writerWithDefaultPrettyPrinter()
			.writeValueAsString(initialState);
		
		// This method sends a message to the new client
        	conn.send("Welcome to the server!");
       		conn.send(json);

        	// This method sends a message to all clients connected
        	broadcast("new connection: " + handshake.getResourceDescriptor());
        	System.out.println("new connection to " + conn.getRemoteSocketAddress());
	
	} catch (JsonProcessingException e) { 
		System.out.println("ERROR: Could not serialize mixer state.");
		e.printStackTrace();

		if (conn != null) { conn.send("could not send initial state."); }
       	}
    }

    @Override
    public void onClose(WebSocket conn, int code, String reason, boolean remote) {
        System.out.println("closed " + conn.getRemoteSocketAddress()
                + " with exit code " + code + " additional info: " + reason);
    }

    @Override
    public void onMessage(WebSocket conn, String message) { 
	    try {
		    JsonNode root = mapper.readTree(message);
            JsonNode channels = mapper.readTree(mapper.writeValueAsString(
                    mixer.getChannels()));
            String json = mapper.writeValueAsString(channels);
            String type = root.get("type").asText();
		
		    // This method receives and prints a message from the client
            System.out.println("received message from "
			    + conn.getRemoteSocketAddress() + ": " + message);

            switch(type) {
                case "ERROR":
                    conn.send("[ERROR] Channel " + root.get("channelId").asText()
                            + ": " + root.get("errorMessage").asText());
                    break;
                case "SET_MUTE":
                    mixer.setMute(root.get("channelId").asInt(),
                                  root.get("isMuted").asBoolean());
                    break;
                case "SET_PAN":
                    mixer.setPan(root.get("channelId").asInt(),
                            (float)root.get("panValue").asDouble());
                    break;
                case "SET_FADER":
                    mixer.setFader(root.get("channelId").asInt(),
                            (float)root.get("faderDb").asDouble());
                    break;
                default:
                    conn.send("[ERROR] error processing JSON: No valid message type found");
                    break;
            }
       		    conn.send(json);

        	// This method sends a message to all clients connected
        	// broadcast("new connection: " + handshake.getResourceDescriptor());
        	// System.out.println("new connection to " + conn.getRemoteSocketAddress());
	
	    } catch (JsonProcessingException e) {
		    System.out.println("ERROR: Could not serialize incoming message.");
		    e.printStackTrace();

		    if (conn != null) { conn.send("could not serialize received message."); }
       	}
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
        int port = 8887;

        WebSocketServer server = new SimpleServer(
                new InetSocketAddress("0.0.0.0", port));
        server.start();
    }
}
