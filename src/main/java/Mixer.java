/**
 *
 */
public interface Mixer {
    MixerState getState();

    ChannelState getChannel(int channelId);
    void setMute(int channelId, boolean muted);
    void setPan(int channelId, float panValue);
    void setFader(int channelId, float faderDb);
}
