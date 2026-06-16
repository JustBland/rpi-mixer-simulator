package server.messages;

import mixer.*;

public class InitialStateMessage implements Message {
    private final MixerState mixerState;
    private final String type;

    public InitialStateMessage(MixerState mixerState) {
        this.type = "INITIAL_STATE";
        this.mixerState = mixerState;
    }

    // GETTERS
    @Override
    public String getType() { return this.type; }
    public MixerState getState() { return this.mixerState; }
}
