package org.example;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import com.google.gson.Gson;

public class FlightUI extends Application {
    private TableView<FlightDisplay> table;
    private Label statusLabel;
    private TextField apiKeyField;
    private FlightApiClient apiClient;
    private Gson gson = new Gson();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Flight Information");

        // Create UI components
        statusLabel = new Label("Enter API key to load flights");
        apiKeyField = new TextField();
        apiKeyField.setPromptText("Enter your AviationStack API key");
        
        // Search controls
        TextField airlineField = new TextField();
        airlineField.setPromptText("Airline (e.g., AA)");
        TextField flightField = new TextField();
        flightField.setPromptText("Flight Number (e.g., AA123)");
        TextField depField = new TextField();
        depField.setPromptText("From (e.g., JFK)");
        TextField arrField = new TextField();
        arrField.setPromptText("To (e.g., LAX)");
        
        Button loadButton = new Button("Load All");
        Button searchAirlineBtn = new Button("Search Airline");
        Button searchFlightBtn = new Button("Search Flight");
        Button searchRouteBtn = new Button("Search Route");
        Button sampleButton = new Button("Sample Data");
        table = createFlightTable();

        loadButton.setOnAction(e -> loadRealData());
        searchAirlineBtn.setOnAction(e -> searchByAirline(airlineField.getText()));
        searchFlightBtn.setOnAction(e -> searchByFlight(flightField.getText()));
        searchRouteBtn.setOnAction(e -> searchByRoute(depField.getText(), arrField.getText()));
        sampleButton.setOnAction(e -> loadSampleData());

        HBox searchBox1 = new HBox(10, airlineField, searchAirlineBtn, flightField, searchFlightBtn);
        HBox searchBox2 = new HBox(10, depField, arrField, searchRouteBtn);
        HBox buttonBox = new HBox(10, loadButton, sampleButton);
        
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.getChildren().addAll(statusLabel, apiKeyField, searchBox1, searchBox2, buttonBox, table);

        Scene scene = new Scene(root, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private TableView<FlightDisplay> createFlightTable() {
        TableView<FlightDisplay> table = new TableView<>();
        
        TableColumn<FlightDisplay, String> flightCol = new TableColumn<>("Flight");
        flightCol.setCellValueFactory(new PropertyValueFactory<>("flightNumber"));
        
        TableColumn<FlightDisplay, String> airlineCol = new TableColumn<>("Airline");
        airlineCol.setCellValueFactory(new PropertyValueFactory<>("airline"));
        
        TableColumn<FlightDisplay, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        
        TableColumn<FlightDisplay, String> departureCol = new TableColumn<>("Departure");
        departureCol.setCellValueFactory(new PropertyValueFactory<>("departure"));
        
        TableColumn<FlightDisplay, String> arrivalCol = new TableColumn<>("Arrival");
        arrivalCol.setCellValueFactory(new PropertyValueFactory<>("arrival"));

        table.getColumns().addAll(flightCol, airlineCol, statusCol, departureCol, arrivalCol);
        return table;
    }

    public void handleApiResponse(String jsonResponse) {
        handleApiResponse(jsonResponse, null);
    }
    
    public void handleApiResponse(String jsonResponse, String highlightFlight) {
        try {
            ApiResponse response = gson.fromJson(jsonResponse, ApiResponse.class);
            
            if (response.getData() == null || response.getData().isEmpty()) {
                statusLabel.setText("No flight data available");
                return;
            }

            ObservableList<FlightDisplay> flights = FXCollections.observableArrayList();
            FlightDisplay foundFlight = null;
            
            for (Flight flight : response.getData()) {
                FlightDisplay display = new FlightDisplay(
                    flight.getFlight() != null ? flight.getFlight().getNumber() : "N/A",
                    flight.getAirline() != null ? flight.getAirline().getName() : "N/A",
                    flight.getFlightStatus() != null ? flight.getFlightStatus() : "Unknown",
                    flight.getDeparture() != null ? flight.getDeparture().getAirport() : "N/A",
                    flight.getArrival() != null ? flight.getArrival().getAirport() : "N/A"
                );
                flights.add(display);
                
                if (highlightFlight != null && display.getFlightNumber().contains(highlightFlight)) {
                    foundFlight = display;
                }
            }
            
            table.setItems(flights);
            
            if (foundFlight != null) {
                table.getSelectionModel().select(foundFlight);
                table.scrollTo(foundFlight);
                statusLabel.setText("Found flight " + highlightFlight + " (" + flights.size() + " total)");
            } else {
                statusLabel.setText("Loaded " + flights.size() + " flights");
            }
            
        } catch (Exception e) {
            statusLabel.setText("Error parsing response: " + e.getMessage());
        }
    }

    private void loadRealData() {
        String apiKey = apiKeyField.getText().trim();
        if (apiKey.isEmpty()) {
            statusLabel.setText("Please enter API key");
            return;
        }
        
        if (apiClient == null) {
            apiClient = new FlightApiClient(apiKey);
        }
        
        statusLabel.setText("Loading flights...");
        
        apiClient.getFlights()
            .thenAccept(this::handleApiResponse)
            .exceptionally(throwable -> {
                statusLabel.setText("Error: " + throwable.getMessage());
                return null;
            });
    }
    
    private void loadSampleData() {
        String sampleJson = """
        {
            "pagination": {"limit": 100, "offset": 0, "count": 1, "total": 1},
            "data": [{
                "flight_date": "2024-01-15",
                "flight_status": "scheduled",
                "departure": {"airport": "John F Kennedy International", "iata": "JFK"},
                "arrival": {"airport": "Los Angeles International", "iata": "LAX"},
                "airline": {"name": "American Airlines", "iata": "AA"},
                "flight": {"number": "AA123", "iata": "AA123"}
            }]
        }
        """;
        handleApiResponse(sampleJson);
    }
    
    private void searchByAirline(String airline) {
        if (airline.trim().isEmpty()) {
            statusLabel.setText("Enter airline code");
            return;
        }
        
        String apiKey = apiKeyField.getText().trim();
        if (apiKey.isEmpty()) {
            statusLabel.setText("Please enter API key");
            return;
        }
        
        if (apiClient == null) {
            apiClient = new FlightApiClient(apiKey);
        }
        
        statusLabel.setText("Searching flights for " + airline + "...");
        apiClient.getFlightsByAirline(airline.trim())
            .thenAccept(this::handleApiResponse)
            .exceptionally(throwable -> {
                statusLabel.setText("Error: " + throwable.getMessage());
                return null;
            });
    }
    
    private void searchByFlight(String flightNumber) {
        if (flightNumber.trim().isEmpty()) {
            statusLabel.setText("Enter flight number");
            return;
        }
        
        String apiKey = apiKeyField.getText().trim();
        if (apiKey.isEmpty()) {
            statusLabel.setText("Please enter API key");
            return;
        }
        
        if (apiClient == null) {
            apiClient = new FlightApiClient(apiKey);
        }
        
        statusLabel.setText("Searching for flight " + flightNumber + "...");
        String searchTerm = flightNumber.trim();
        apiClient.getFlightByNumber(searchTerm)
            .thenAccept(response -> handleApiResponse(response, searchTerm))
            .exceptionally(throwable -> {
                statusLabel.setText("Error: " + throwable.getMessage());
                return null;
            });
    }
    
    private void searchByRoute(String departure, String arrival) {
        if (departure.trim().isEmpty() || arrival.trim().isEmpty()) {
            statusLabel.setText("Enter both departure and arrival airports");
            return;
        }
        
        String apiKey = apiKeyField.getText().trim();
        if (apiKey.isEmpty()) {
            statusLabel.setText("Please enter API key");
            return;
        }
        
        if (apiClient == null) {
            apiClient = new FlightApiClient(apiKey);
        }
        
        statusLabel.setText("Searching flights from " + departure + " to " + arrival + "...");
        apiClient.getFlightsByRoute(departure.trim(), arrival.trim())
            .thenAccept(this::handleApiResponse)
            .exceptionally(throwable -> {
                statusLabel.setText("Error: " + throwable.getMessage());
                return null;
            });
    }

    public static void main(String[] args) {
        launch(args);
    }

    // Simple data class for table display
    public static class FlightDisplay {
        private String flightNumber;
        private String airline;
        private String status;
        private String departure;
        private String arrival;

        public FlightDisplay(String flightNumber, String airline, String status, String departure, String arrival) {
            this.flightNumber = flightNumber;
            this.airline = airline;
            this.status = status;
            this.departure = departure;
            this.arrival = arrival;
        }

        public String getFlightNumber() { return flightNumber; }
        public String getAirline() { return airline; }
        public String getStatus() { return status; }
        public String getDeparture() { return departure; }
        public String getArrival() { return arrival; }
    }
}