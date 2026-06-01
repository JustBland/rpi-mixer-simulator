/**
 * Jackson Tree Model Main
 */
package server;
import com.fasterxml.jackson.databind.*;

public class JacksonTreeTest {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        String incoming = """
                {
                  "type": "SET_FADER",
                  "channelId": 1,
                  "valueDb": -6.0
                }
                """;

        JsonNode root = mapper.readTree(incoming);

        System.out.println(root.get("type").asText());
        System.out.println(root.get("channelId").asInt());
        System.out.println(root.get("valueDb").asDouble());
    }
}