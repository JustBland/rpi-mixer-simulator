package server.messages;

public class SetPanMessage implements Message {
    private final float panValue;
    private final String type;

    public SetPanMessage(float panValue) {
        this.type = "SET_FADER";
        this.panValue = panValue;
    }

    // GETTERS
    @Override
    public String getType() { return this.type; }
    public float getFaderDb() { return this.panValue; }
}
