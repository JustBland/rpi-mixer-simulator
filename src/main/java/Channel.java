/**
 *
 */
public class Channel {
    private int channelID;
    private String name;
    private boolean muted;
    private float faderDb;
    private float pan;

    public Channel(String name, int channelID) {
        this.channelID = channelID;
        this.name = name;
        this.muted = false;
        this.faderDb = 0.0f;
        this.pan = 0.0f;
    }


    public int getChannelID() { return channelID; }
    public void setChannelID(int channelID) { this.channelID = channelID; }

    public String getName() { return name; }
    public void setChannel(String name) { this.name = name; }

    public boolean isMuted() { return muted; }
    public void setMuted(boolean muted) { this.muted = muted; }

    public float getPan() {return pan; }
    public void setPan(float pan) { this.pan = pan; }

    public float getFaderDb() { return faderDb; }
    public void setFaderDb(float faderDb) { this.faderDb = faderDb; }


}
