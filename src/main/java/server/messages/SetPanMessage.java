package server.messages;

public class SetPanMessage implements Message {
    private final String type;
    private final int    channelId;
    private final float  panValue;

    public SetPanMessage(int channelId, float panValue) {
        this.type = "SET_FADER";
	this.channelId = channelId;
        this.panValue = panValue;
    }

    // GETTERS
    @Override
    public String getType() { return this.type; }
    
    @Override
    public int getChannelId() { return this.channelId; }
    
    public float getFaderDb() { return this.panValue; }
}
