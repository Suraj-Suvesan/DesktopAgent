import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import org.json.JSONObject;

public class OInteract {
    private static String personality = "";

    private static String name = "fella";

    public static String getName(){
        return name;
    }

    public void changePersonality(String c) {
        personality = c;
    }

    public void changeName(String n){
        name = n;
    }

    public void promptf(String r) throws URISyntaxException, IOException, InterruptedException {
        String history = MemoryManager.loadConversation();
        //System.out.print(history);
        r = personality + "\nchat history:\n" + history + "\n" + r;
        String prompt = r.replace("\"", "\\\"");  // escape quotes safely

        // Use JSONObject to avoid bad escaping
        JSONObject jsonObj = new JSONObject();
        jsonObj.put("model", "llama3:8b");
        jsonObj.put("prompt", prompt);
        jsonObj.put("stream", false);

        String json = jsonObj.toString();  // clean and safe

        /*String json = String.format("""
            {
              "model": "llama3:8b",
              "prompt": "%s",
              "stream": false
            }
            """, prompt);*/

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI("http://localhost:11434/api/generate"))
                .header("Content-Type", "application/json")
                .POST(BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

       /* System.out.println("DEBUG ONLY: RAW RESPONSE FROM OLLAMA:");
        System.out.println(response.body());  // debug: print entire JSON*/

        String parsed = extractResponse(response.body());
        System.out.println(name + ": " + parsed);

        MemoryManager.updateConversation(prompt, parsed);
    }

    private static String extractResponse(String json) {
        try {
            JSONObject obj = new JSONObject(json);
            return obj.getString("response").trim();
        } catch (Exception e) {
            return "ERROR: Could not parse Ollama's response: " + e.getMessage();
        }
    }
}
