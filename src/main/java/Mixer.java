/**
 *
 */
public interface Mixer {
    MixerState getState();

    void setMute(int channelID, boolean muted);
    void setPanValue(int channelID, float panValue);
    void setFaderDb(int channelID, float faderDb);
}
