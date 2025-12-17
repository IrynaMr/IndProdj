package com.example.demo;

public class Booking {
    private String film;
    private String date;
    private String seat;
    private String status;

    public Booking(String film, String date, String seat, String status) {
        this.film = film;
        this.date = date;
        this.seat = seat;
        this.status = status;
    }

    public String getFilm() { return film; }
    public void setFilm(String film) { this.film = film; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getSeat() { return seat; }
    public void setSeat(String seat) { this.seat = seat; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
