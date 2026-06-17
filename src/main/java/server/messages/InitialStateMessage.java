package server.messages;

import mixer.*;

public class InitialStateMessage {
    private final String     type;
    private final MixerState mixerState;

    public InitialStateMessage(MixerState mixerState) {
        this.type = "INITIAL_STATE";
        this.mixerState = mixerState;
    }

    // GETTERS
    public String getType() { return this.type; }
    public MixerState getState() { return this.mixerState; }
}
