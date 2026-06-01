/**
 * <p>
 *     {@code Mixer} is barebones implementation of a digital audio mixer.
 *     Establishes basic channel functionality: Mute, pan, and the fader.
 * </p>
 */
package mixer;

public interface Mixer {
    MixerState   getState();
    ChannelState getChannel(int channelId);
    int          getChannelCount();

    void setMute(int channelId, boolean muted);
    void setPan(int channelId, float panValue);
    void setFader(int channelId, float faderDb);
}