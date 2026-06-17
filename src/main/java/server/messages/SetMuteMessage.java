package server.messages;

public class SetMuteMessage implements Message {
    private final String  type;
    private final int     channelId;
    private final boolean isMuted;

    public SetMuteMessage(int channelId, boolean isMuted) {
        this.type = "SET_MUTE";
	this.channelId = channelId;
        this.isMuted = isMuted;
    }

    // GETTERS
    @Override
    public String getType() { return this.type; }

    @Override
    public int getChannelId() { return this.channelId; }
    
    public boolean getIsMuted() { return this.isMuted; }
}
