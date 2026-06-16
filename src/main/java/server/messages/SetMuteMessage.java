package server.messages;

public class SetMuteMessage implements Message {
    private final boolean isMuted;
    private final String type;

    public SetMuteMessage(boolean isMuted) {
        this.type = "SET_MUTE";
        this.isMuted = isMuted;
    }

    // GETTERS
    @Override
    public String getType() { return this.type; }
    public boolean getIsMuted() { return this.isMuted; }
}
