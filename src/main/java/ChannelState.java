/**
 *
 */
public class ChannelState {
    private int channelID;
    private String name;
    private boolean muted;
    private float faderDb;
    private float panValue;

    public ChannelState(int channelID, String name) {
        this.channelID = channelID;
        this.name = name;
        this.muted = false;
        this.panValue = 0.0f;
        this.faderDb = 0.0f;
    }


    public int getChannelID() { return channelID; }
    public void setChannelID(int channelID) { this.channelID = channelID; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public boolean isMuted() { return muted; }
    public void setMuted(boolean muted) { this.muted = muted; }

    public float getPanValue() {return panValue; }
    public void setPanValue(float panValue) { this.panValue = panValue; }

    public float getFaderDb() { return faderDb; }
    public void setFaderDb(float faderDb) { this.faderDb = faderDb; }


}
