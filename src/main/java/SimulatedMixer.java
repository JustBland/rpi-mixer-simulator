import java.nio.channels.Channel;

/**
 *
 */
public class SimulatedMixer implements Mixer {
    private MixerState state;
    private int ChannelCount;
    private ChannelState[] channels;

    public SimulatedMixer(int ChannelCount) {
        this.ChannelCount = ChannelCount;
        this.channels = new ChannelState[ChannelCount];
        initChannels(channels);
    }

    @Override
    public MixerState getState() { return this.state; }

    @Override
    public void setMute(int channelID, boolean muted) {
        channels[channelID].setMuted(muted);
    }

    @Override
    public void setPanValue(int channelID, float panValue) {
        channels[channelID].setPanValue(panValue);
    }

    @Override
    public void setFaderDb(int channelID, float faderDb) {
        channels[channelID].setFaderDb(faderDb);
    }

    /**
     * initChannels: Initialize all channels to a default state.
     */
    private void initChannels(ChannelState[] channels) {
        int i = 0;

        for ( ChannelState channel : channels ) {
            channel = new ChannelState(i, "Channel " + (i + 1));
            i++;
        }
    }
}
