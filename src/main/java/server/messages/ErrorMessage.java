package server.messages;

import mixer.MixerState;

public class ErrorMessage implements Message {
    private final String type;

    public ErrorMessage() {
        this.type = "ERROR";
    }

    // GETTERS
    @Override
    public String getType() { return this.type; }
}
