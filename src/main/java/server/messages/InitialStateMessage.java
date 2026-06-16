package server.messages;

import mixer.MixerState;

public class InitialStateMessage implements Message {
    private final MixerState mixerState;
    private final String type;

    public InitialStateMessage(MixerState mixerState) {
        this.type = "INITIAL_STATE";
        this.mixerState = mixerState;
    }

    @Override
    public String getType() {
        return this.type;
    }
}
