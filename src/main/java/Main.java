/**
 *
 */
import com.fasterxml.jackson.databind.*;
import mixer.SimulatedMixer;
import server.*;
import server.messages.*;

public class Main {
    public static void main(String[] args) throws Exception {
        SimulatedMixer mixer = new SimulatedMixer(8);
        ObjectMapper mapper = new ObjectMapper();

        System.out.println(mixer);

        mixer.setMute(1, true);
        mixer.setMute(7, true);
        mixer.setMute(3, true);
//        mixer.setMute(9, true);
//        mixer.setMute(15, true);
//        mixer.setMute(24, true);

        mixer.setPan(3, 0.1f);
        mixer.setPan(8, -0.1f);
//        mixer.setPan(14, 0.8f);
//        mixer.setPan(26, -0.7f);
//        mixer.setPan(31, -16f);
//        mixer.setPan(21, 10f);

        mixer.setFader(2, 5.0f);
        mixer.setFader(5, 6.75f);
//        mixer.setFader(11, 1.9f);
//        mixer.setFader(20, -3.85f);
//        mixer.setFader(24, -15.0f);
//        mixer.setFader(32, -80.0f);

        InitialStateMessage initialState = new InitialStateMessage(mixer.getState());

        JsonNode root = mapper.readTree(
                mapper.writeValueAsString(initialState));

        System.out.println(mapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(initialState));

        System.out.println(root.get("type").asText());

        JsonNode channels = root.get("state").get("channels");

        JsonNode firstChannel = channels.get(0);

        System.out.println(firstChannel.get("channelId").asInt());
        System.out.println(firstChannel.get("name").asText());
        System.out.println(firstChannel.get("muted").asBoolean());
        System.out.println(firstChannel.get("faderDb").asDouble());
        System.out.println(firstChannel.get("pan").asDouble());
    }
}