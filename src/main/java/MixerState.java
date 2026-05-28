/**
 *
 */
public class MixerState {
    final private ChannelState[] channels;

    public MixerState(int channelCount) {
        this.channels = new ChannelState[channelCount];

        // Initialize channels
        for ( int i = 0; i < channelCount; i++ ) {
            channels[i] = new ChannelState(i + 1, "Channel " + (i + 1));
        }
    }

    public ChannelState getChannel(int channelId) {
        return channels[channelId - 1];
    }

    public int getChannelCount() { return channels.length; }

    @Override
    public String toString() {
        String mixerInfo = "";

        for (int i = 0; i <= channels.length - 1; i++) {
            mixerInfo += channels[i].toString() + "\n";
        }

        return mixerInfo;
    }
}
