/**
 * <p>
 *     {@code mixer.SimulatedMixer} simulates a digital audio mixer. Implements the
 *     mixer interface, providing a few basic channel strip functions: mute,
 *     pan, and the fader. Each object constructed requires a specified channel
 *     count. standard real-world mixer consoles usually have counts that are
 *     multiples of 8, i.e., 8, 16, 24, 32, etc.
 * </p>
 * <p>
 *     This class was tested on a Raspberry Pi 5 and is therefore intended to
 *     be used with such hardware.
 * </p>
 */
package mixer;

public class SimulatedMixer implements Mixer {
    private final MixerState state;
    private final int channelCount;

    public SimulatedMixer(int channelCount) {
        this.state = new MixerState(channelCount);
        this.channelCount = channelCount;
    }

    @Override
    public MixerState getState() { return this.state; }

    @Override
    public ChannelState getChannel(int channelId) {
        return state.getChannel(channelId);
    }

    @Override
    public ChannelState[] getChannels() { return this.state.getChannels(); }

    public int getChannelCount() {
        return this.channelCount;
    }

    @Override
    public void setMute(int channelId, boolean mute) {
        state.getChannel(channelId).setMute(mute);
    }

    @Override
    public void setPan(int channelId, float panValue) {
        state.getChannel(channelId).setPanValue(panValue);
    }

    @Override
    public void setFader(int channelId, float faderDb) {
        state.getChannel(channelId).setFaderDb(faderDb);
    }

    @Override
    public String toString() {
        return state.toString();
    }
}