package server.messages;

import mixer.MixerState;

public class ErrorMessage implements Message {
    private final String type;
    private final int    channelId;

    public ErrorMessage(int channelId) {
        this.type = "ERROR";
	this.channelId = channelId; 
    }

    // GETTERS
    @Override
    public String getType() { return this.type; }

    @Override
    public int getChannelId() { return this.channelId; }
}
