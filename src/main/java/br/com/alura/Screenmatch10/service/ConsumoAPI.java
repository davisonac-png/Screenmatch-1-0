package br.com.alura.Screenmatch10.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsumoAPI {

    private final HttpClient client = HttpClient.newHttpClient();

    // Para APIs simples (OMDb, ViaCEP, etc)
    public String obterDados(String endereco) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endereco))
                .GET()
                .build();

        try {
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());
            return response.body();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Erro ao consumir API: " + endereco, e);
        }
    }

    // Para APIs que exigem header de autenticação (Unsplash)
    public String obterDadosComHeader(String endereco, String apiKey) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endereco))
                .header("Authorization", "Client-ID " + apiKey)
                .GET()
                .build();

        try {
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());
            return response.body();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Erro ao consumir API com header: " + endereco, e);
        }
    }
}
