package com.example.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class BookingController {

    @FXML private Button A1;
    @FXML private Button A2;
    @FXML private Button B1;
    @FXML private Button B2;
    @FXML private Button C1;
    @FXML private Button C2;

    @FXML private Button btnOk;
    @FXML private Button btnCancel;
    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private TextField totalField;

    private final Set<String> occupiedSeats = new HashSet<>();
    private final Set<String> selectedSeats = new HashSet<>();
    private static final int PRICE_PER_SEAT = 150;

    @FXML
    public void initialize() {


        occupiedSeats.add("B2");
        occupiedSeats.add("C2");

        setupSeat(A1);
        setupSeat(A2);
        setupSeat(B1);
        setupSeat(B2);
        setupSeat(C1);
        setupSeat(C2);

        updateTotal();
        refreshSeats();
    }

    private void setupSeat(Button btn) {
        if (btn == null) return;

        btn.setOnAction(e -> {
            String seat = btn.getText();

            if (occupiedSeats.contains(seat)) return;

            if (selectedSeats.contains(seat)) {
                selectedSeats.remove(seat);
            } else {
                selectedSeats.add(seat);
            }

            updateTotal();
            refreshSeats();
        });
    }

    private void updateTotal() {
        int total = selectedSeats.size() * PRICE_PER_SEAT;
        totalField.setText(total + " грн");
    }

    private void refreshSeats() {
        paint(A1); paint(A2);
        paint(B1); paint(B2);
        paint(C1); paint(C2);
    }

    private void paint(Button btn) {
        if (btn == null) return;

        String seat = btn.getText();
        String base = "-fx-background-radius: 999; -fx-border-radius: 999; -fx-border-width: 2;";

        if (occupiedSeats.contains(seat)) {
            btn.setDisable(true);
            btn.setStyle(base +
                    "-fx-background-color:#d60b0b;" +
                    "-fx-border-color:#d60b0b;" +
                    "-fx-text-fill:white;");
            return;
        }

        btn.setDisable(false);

        if (selectedSeats.contains(seat)) {
            btn.setStyle(base +
                    "-fx-background-color:#27b24c;" +
                    "-fx-border-color:#27b24c;" +
                    "-fx-text-fill:white;");
        } else {

            btn.setStyle(base +
                    "-fx-background-color:#ecf0f1;" +
                    "-fx-border-color:#7f8c8d;" +
                    "-fx-text-fill:black;");
        }
    }

    @FXML
    void openBookingWindow(ActionEvent event) {

        if (event.getSource() == btnOk) {

            if (selectedSeats.isEmpty()) return;
            if (nameField.getText().isBlank()) return;
            if (emailField.getText().isBlank()) return;

            for (String seat : selectedSeats) {
                CollectionBooking.getInstance().add(
                        new Booking(
                                "Ілюзія обману",
                                "20.09.2025",
                                seat,
                                "Заброньовано"
                        )
                );
                occupiedSeats.add(seat);
            }

            selectedSeats.clear();
            updateTotal();
            refreshSeats();
        }

        open(event, "ind3.fxml", 600, 400);
    }

    @FXML
    void cancelBooking(ActionEvent event) {
        open(event, "ind1.fxml", 620, 400);
    }

    private void open(ActionEvent event, String fxml, int w, int h) {
        try {
            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            currentStage.close();

            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(fxml));
            Scene scene = new Scene(loader.load(), w, h);
            scene.getStylesheets().add(getClass().getResource("file.css").toExternalForm());

            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
