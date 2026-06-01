/**
 *
 */
package server;
import mixer.*;

public class InitialStateMessage implements Message {
    private final MixerState mixerState;
    private final String     type;

    public InitialStateMessage(String type, MixerState mixerState) {
        this.type = type;
        this.mixerState = mixerState;
    }

    @Override
    public String getType() {
        return this.type;
    }

    public ChannelState[] getChannels() {
        return mixerState.getChannels();
    }
}