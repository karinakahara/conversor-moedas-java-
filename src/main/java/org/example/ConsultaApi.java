package org.example;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaApi {

    // 1. O CLIENTE É CRIADO AQUI, APENAS UMA VEZ
    // Ele será reutilizado por todas as chamadas ao método buscarTaxaDeConversao
    private final HttpClient client = HttpClient.newHttpClient();

    public double buscarTaxaDeConversao(String apiKey, String baseCode, String targetCode)
            throws IOException, InterruptedException {

        String url_str = "https://v6.exchangerate-api.com/v6/" + apiKey + "/pair/" + baseCode + "/" + targetCode;

        // 2. O CLIENTE NÃO É MAIS CRIADO AQUI, APENAS USADO
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url_str))
                .build();

        // Envia a requisição e pega a resposta
        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());

        // Analisa o JSON
        String jsonResponse = response.body();
        JsonElement root = JsonParser.parseString(jsonResponse);
        JsonObject jsonObject = root.getAsJsonObject();

        // Retorna (devolve) a taxa de conversão
        return jsonObject.get("conversion_rate").getAsDouble();
    }
}