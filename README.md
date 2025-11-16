# Flight Information System

A JavaFX application that displays real-time flight information using the AviationStack API.

## Features

- **Real-time Flight Data**: Fetches live flight information from AviationStack API
- **Multiple Search Options**:
  - Search by airline code (e.g., "AA" for American Airlines)
  - Search by flight number (e.g., "AA123")
  - Search by route (departure and arrival airports)
- **Flight Highlighting**: Automatically highlights and scrolls to found flights
- **Table Display**: Shows flight number, airline, status, departure, and arrival
- **Sample Data**: Test functionality with sample flight data

## Requirements

- Java 17 or higher
- Maven 3.6+
- JavaFX 17+

## Installation & Setup

1. Clone or download the project
2. Navigate to the project directory:
   ```bash
   cd untitled
   ```
3. Run the application:
   ```bash
   mvn javafx:run
   ```

## Usage

### Search Functions

1. **Load All Flights**: Click "Load All" to fetch all available flights
2. **Search by Airline**: Enter airline code (e.g., "AA") and click "Search Airline"
3. **Search by Flight**: Enter flight number (e.g., "AA123") and click "Search Flight"
4. **Search by Route**: Enter departure and arrival airports (e.g., "JFK" to "LAX") and click "Search Route"
5. **Sample Data**: Click "Sample Data" to load test data

### Flight Highlighting

When searching for a specific flight number, the application will:
- Highlight the matching flight in the table
- Automatically scroll to show the found flight
- Display confirmation in the status bar

## API Integration

The application uses the AviationStack API for real-time flight data. You need to:
1. Sign up at [AviationStack](https://aviationstack.com/) to get a free API key
2. Enter your API key in the application's input field

## Project Structure

```
src/main/java/org/example/
├── ApiResponse.java      # Data models for API response
├── FlightApiClient.java  # HTTP client for API calls
└── FlightUI.java         # Main JavaFX application
```

## Dependencies

- **JavaFX Controls**: UI components
- **Gson**: JSON parsing
- **Java HTTP Client**: API communication

## Build

To build the project:
```bash
mvn clean compile
```

To run:
```bash
mvn javafx:run
```