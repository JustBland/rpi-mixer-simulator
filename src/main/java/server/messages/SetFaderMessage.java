package server.messages;

import mixer.MixerState;

public class SetFaderMessage implements Message {
    private final float faderDb;
    private final String type;

    public SetFaderMessage(float faderDb) {
        this.type = "SET_FADER";
        this.faderDb = faderDb;
    }

    // GETTERS
    @Override
    public String getType() { return this.type; }
    public float getFaderDb() { return this.faderDb; }
}
