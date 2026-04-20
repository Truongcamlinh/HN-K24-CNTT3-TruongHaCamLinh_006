package com.session11.hackathon.model;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

public class Flight {
    private Long id;

    @NotBlank(message = "Số hiệu chuyến bay không được để trống")
    @Size(min = 3, max = 25, message = "Số hiệu chuyến bay phải từ 3 đến 25 ký tự")
    private String flightNumber;

    @NotBlank(message = "Điểm đến không được để trống")
    private String destination;

    @NotNull(message = "Thời gian khởi hành không được để trống")
    @Future(message = "Thời gian khởi hành phải là thời gian trong tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime departureTime;

    @NotNull(message = "Giá vé không được để trống")
    @DecimalMin(value = "100.0", message = "Giá vé phải từ 100.0 trở lên")
    @DecimalMax(value = "10000.0", message = "Giá vé không được vượt quá 10.000.0")
    private Double ticketPrice;

    private String airlineLogo;

    public Flight() {
    }

    public Flight(Long id, String flightNumber, String destination, LocalDateTime departureTime, Double ticketPrice, String airlineLogo) {
        this.id = id;
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
        this.ticketPrice = ticketPrice;
        this.airlineLogo = airlineLogo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public Double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(Double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public String getAirlineLogo() {
        return airlineLogo;
    }

    public void setAirlineLogo(String airlineLogo) {
        this.airlineLogo = airlineLogo;
    }
}

