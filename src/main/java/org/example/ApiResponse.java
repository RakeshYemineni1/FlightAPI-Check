package org.example;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ApiResponse {
    private Pagination pagination;
    private List<Flight> data;

    public Pagination getPagination() {
        return pagination;
    }

    public List<Flight> getData() {
        return data;
    }
}

// Nested classes for the API response
class Pagination {
    private int limit;
    private int offset;
    private int count;
    private int total;

    // Getters
    public int getLimit() {
        return limit;
    }
    public int getOffset() {
        return offset;
    }
    public int getCount() {
        return count;
    }
    public int getTotal() {
        return total;
    }
}

class Flight {
    @SerializedName("flight_date")
    private String flightDate;
    @SerializedName("flight_status")
    private String flightStatus;
    private AirportInfo departure;
    private AirportInfo arrival;
    private AirlineInfo airline;
    private FlightDetails flight;

    // Getters for all fields
    public String getFlightDate() {
        return flightDate;
    }
    public String getFlightStatus() {
        return flightStatus;
    }
    public AirportInfo getDeparture() {
        return departure;
    }
    public AirportInfo getArrival() {
        return arrival;
    }
    public AirlineInfo getAirline() {
        return airline;
    }
    public FlightDetails getFlight() {
        return flight;
    }
}

class AirportInfo {
    private String airport;
    private String iata;
    private String icao;
    private String terminal;
    private String gate;

    // Getters
    public String getAirport() {
        return airport;
    }
    public String getIata() {
        return iata;
    }
    public String getIcao() {
        return icao;
    }
    public String getTerminal() {
        return terminal;
    }
    public String getGate() {
        return gate;
    }
}

class AirlineInfo {
    private String name;
    private String iata;
    private String icao;

    // Getters
    public String getName() {
        return name;
    }
    public String getIata() {
        return iata;
    }
    public String getIcao() {
        return icao;
    }
}

class FlightDetails {
    private String number;
    private String iata;
    private String icao;

    // Getters
    public String getNumber() {
        return number;
    }
    public String getIata() {
        return iata;
    }
    public String getIcao() {
        return icao;
    }
}