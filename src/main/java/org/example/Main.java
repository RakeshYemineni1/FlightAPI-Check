package org.example;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        String apiKey = "2512f0dbca65a98f70c89ef00775682c";
        String apiUrl = "https://api.aviationstack.com/v1/flights?access_key=" + apiKey;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) { // Check for a successful response code
                String jsonResponse = response.body();
                Gson gson = new Gson();

                ApiResponse apiResponse = gson.fromJson(jsonResponse, ApiResponse.class);

                List<Flight> flights = apiResponse.getData();

                if (flights != null && !flights.isEmpty()) {
                    Flight firstFlight = flights.get(0);

                    System.out.println("API call was successful!");
                    System.out.println("Flight Number: " + firstFlight.getFlight().getNumber());
                    System.out.println("Flight Status: " + firstFlight.getFlightStatus());
                    System.out.println("Departure IATA: " + firstFlight.getDeparture().getIata());
                    System.out.println("Departure Airport: " + firstFlight.getDeparture().getAirport());
                } else {
                    System.out.println("No flight data found.");
                }

            } else {
                System.err.println("API request failed with status code: " + response.statusCode());
                System.err.println("Response body: " + response.body());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
