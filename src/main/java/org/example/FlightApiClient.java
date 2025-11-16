package org.example;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public class FlightApiClient {
    private final HttpClient client;
    private final String apiKey;
    
    public FlightApiClient(String apiKey) {
        this.client = HttpClient.newHttpClient();
        this.apiKey = apiKey;
    }
    
    public CompletableFuture<String> getFlights() {
        String url = "http://api.aviationstack.com/v1/flights?access_key=" + apiKey;
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        
        return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body);
    }
    
    public CompletableFuture<String> getFlightsByAirline(String airlineCode) {
        String url = "http://api.aviationstack.com/v1/flights?access_key=" + apiKey + "&airline_iata=" + airlineCode;
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        
        return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body);
    }
    
    public CompletableFuture<String> getFlightsByRoute(String depIata, String arrIata) {
        String url = "http://api.aviationstack.com/v1/flights?access_key=" + apiKey + "&dep_iata=" + depIata + "&arr_iata=" + arrIata;
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        
        return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body);
    }
    
    public CompletableFuture<String> getFlightByNumber(String flightNumber) {
        String url = "http://api.aviationstack.com/v1/flights?access_key=" + apiKey + "&flight_iata=" + flightNumber;
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        
        return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body);
    }
}