/**
 * <p>
 *     {@code ChannelState} is responsible for monitoring the state of every
 *     individual channel in a Mixer object. Each channel's data is modified,
 *     stored, and accessed through a ChannelState object.
 * </p>
 */
public class ChannelState {
    final private int channelId;
    private String name;
    private boolean mute;
    private float faderDb;
    private float panValue;

    public ChannelState(int channelId, String name) {
        if (channelId < 0) {
            throw new IllegalArgumentException("Invalid channel ID number: " +
                    "value cannot be lower than 0");
        }
        else { this.channelId = channelId; }

        setName(name);
        setMute(false);
        setPanValue(0.0f);
        setFaderDb(0.0f);
    }

    /*
     * ACCESSORS
     */
    public int getChannelId() { return channelId; }

    public String getName() { return name; }

    public boolean isMuted() { return mute; }

    public float getPan() {return panValue; }

    public float getFaderDb() { return faderDb; }

    /*
     * MUTATORS
     */
    public void setName(String name) {
        this.name = name;
    }

    public void setMute(boolean mute) {
        this.mute = mute;
    }

    public void setPanValue(float panValue) {
        if (panValue < -1.0f) { this.panValue = -1.0f; }
        else if (panValue > 1.0f) { this.panValue = 1.0f; }
        else { this.panValue = panValue; }
    }

    public void setFaderDb(float faderDb) {
        this.faderDb = faderDb;
    }

    /*
     * METHODS
     */
    @Override
    public String toString() {
        return this.getName()
                + " --> Muted: " + this.isMuted()
                + " - Pan: " + this.getPan()
                + " - Db: "  + this.getFaderDb();
    }
}