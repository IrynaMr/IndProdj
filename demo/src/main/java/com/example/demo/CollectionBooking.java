package com.example.demo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CollectionBooking {

    private static CollectionBooking instance;
    private final ObservableList<Booking> bookingList = FXCollections.observableArrayList();

    private CollectionBooking() {}

    public static CollectionBooking getInstance() {
        if (instance == null) instance = new CollectionBooking();
        return instance;
    }

    public ObservableList<Booking> getBookingList() {
        return bookingList;
    }

    public void add(Booking booking) {
        bookingList.add(booking);
    }

    public void delete(Booking booking) {
        bookingList.remove(booking);
    }
}
