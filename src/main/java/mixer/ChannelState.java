/**
 * <p>
 *     {@code ChannelState} is responsible for monitoring the state of every
 *     individual channel in a Mixer object. Each channel's data is modified,
 *     stored, and accessed through a ChannelState object.
 * </p>
 */
package mixer;

public class ChannelState {
    final private int channelId;  // ID number in name; i.e., 1 in "Channel 1"
    private String    name;       // Name of channel
    private boolean   mute;       // Tracks whether channel is muted or not
    private float     faderDb;    // dBV (decibel volt) value
    private float     panValue;   // Decimal -1.0 to 1.0 for 100% L to 100% R

    public ChannelState(int channelId, String name) {
        if (channelId < 0) {
            throw new IllegalArgumentException("Invalid channel ID number: " +
                    "value cannot be lower than 0");
        }
        else { this.channelId = channelId; }

        setName(name);
        setMute(false);
        setPanValue(0.0f);
        setFaderDb(-80.0f);
    }

    /* ACCESSORS */
    public int getChannelId() { return channelId; }

    public String getName() { return name; }

    public boolean isMuted() { return mute; }

    public float getPan() {return panValue; }

    public float getFaderDb() { return faderDb; }

    /* MUTATORS */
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

    // Measured in dBv; mixer simulates voltage and calculates accordingly
    // Values range from -80 dbv to +10 dBv, or 0.0001 V to ~3.1623 V
    public void setFaderDb(float faderDb) {
        if (faderDb < -80.0f) { this.faderDb = -80.0f; }
        else if (faderDb > 10.0f) { this.faderDb = 10.0f; }
        else { this.faderDb = faderDb; }
    }

    /* METHODS */
    @Override
    public String toString() {
        return this.getName()
                + " --> Muted: " + this.isMuted()
                + " - Pan: " + this.getPan()
                + " - Db: "  + this.getFaderDb();
    }
}