/**
 *
 */
public class ChannelState {
    final private int channelId;
    private String name;
    private boolean mute;
    private float faderDb;
    private float panValue;

    public ChannelState(int channelId, String name) {
        this.channelId = channelId;
        this.name = name;
        this.mute = false;
        this.panValue = 0.0f;
        this.faderDb = 0.0f;
    }


    public int getChannelId() { return channelId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public boolean isMuted() { return mute; }
    public void setMute(boolean mute) { this.mute = mute; }

    public float getPan() {return panValue; }
    public void setPanValue(float panValue) { this.panValue = panValue; }

    public float getFaderDb() { return faderDb; }
    public void setFaderDb(float faderDb) { this.faderDb = faderDb; }


}
