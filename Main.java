
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) throws Exception {

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://rickandmortyapi.com/api/character"))
            .GET()
            .build();

        HttpResponse<String> response = client.send(
            request,
            HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() == 200) {

            String json = response.body();

            Pattern pattern = Pattern.compile(
                "\"id\":(\\d+),\"name\":\"([^\"]+)\".*?\"status\":\"([^\"]+)\".*?\"species\":\"([^\"]+)\""
            );

            Matcher matcher = pattern.matcher(json);

            System.out.println("===== RICK AND MORTY CHARACTERS =====");

            while (matcher.find()) {
                System.out.println("-------------------------");
                System.out.println("ID: " + matcher.group(1));
                System.out.println("Name: " + matcher.group(2));
                System.out.println("Status: " + matcher.group(3));
                System.out.println("Species: " + matcher.group(4));
            }

        } else {
            System.out.println("Erreur HTTP : " + response.statusCode());
        }
    }
}
