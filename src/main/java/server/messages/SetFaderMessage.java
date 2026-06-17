package server.messages;

import mixer.MixerState;

public class SetFaderMessage implements Message {
    private final String type;
    private final int    channelId;
    private final float  faderDb;

    public SetFaderMessage(int channelId, float faderDb) {
        this.type = "SET_FADER";
	this.channelId = channelId;
        this.faderDb = faderDb;
    }

    // GETTERS
    @Override
    public String getType() { return this.type; }
    
    @Override
    public int getChannelId() { return this.channelId; }
    
    public float getFaderDb() { return this.faderDb; }
}
