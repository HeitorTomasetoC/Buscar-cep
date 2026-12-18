import java.net.http.*;

public class ViaCepClient {
    public String buscar(String cep) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String url  = "https://viacep.com.br/ws/01001000/json/";
        HttpRequest request = HttpRequest.newBuilder()
            .uri(java.net.URI.create(url))
            .GET()
            .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }
}