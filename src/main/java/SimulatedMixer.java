/**
 *
 */
public class SimulatedMixer implements Mixer {
    private final MixerState state;

    public SimulatedMixer(int channelCount) {
        this.state = new MixerState(channelCount);
    }

    @Override
    public MixerState getState() { return this.state; }

    @Override
    public ChannelState getChannel(int channelId) {
        return state.getChannel(channelId);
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