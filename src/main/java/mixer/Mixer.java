/**
 * <p>
 *     {@code Mixer} is barebones implementation of a digital audio mixer.
 *     Establishes basic channel functionality: Mute, pan, and the fader.
 * </p>
 */
package mixer;

public interface Mixer {
    ChannelState getChannel(int channelId);
    int          getChannelCount();

    MixerState   getState();
    ChannelState[] getChannels();
    void setMute(int channelId, boolean muted);
    void setPan(int channelId, float panValue);
    void setFader(int channelId, float faderDb);
}