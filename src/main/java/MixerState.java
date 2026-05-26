/**
 *
 */
public class MixerState {
    final private ChannelState[] channels;

    public MixerState(int channelCount) {
        this.channels = new ChannelState[channelCount];

        // Initialize channels
        for ( int i = 1; i < channelCount; i++ ) {
            channels[i] = new ChannelState(i, "Channel " + (i + 1));
        }
    }

    public ChannelState getChannel(int channelId) {
        return channels[channelId];
    }

    public int getChannelCount() {
        return channels.length;
    }
}
