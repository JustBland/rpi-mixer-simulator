package server.messages;

public class ErrorMessage implements Message {
    private final String type;
    private final int    channelId;
    private final String errorMessage;

    public ErrorMessage(int channelId, String errorMessage) {
        this.type = "ERROR";
	    this.channelId = channelId;
        this.errorMessage = errorMessage;
    }

    // GETTERS
    @Override
    public String getType() { return this.type; }

    @Override
    public int getChannelId() { return this.channelId; }

    public String getErrorMessage() { return this.errorMessage; }
}
