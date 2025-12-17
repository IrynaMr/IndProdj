package com.example.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class MyBookingsController {

    @FXML private TableView<Booking> myBookingsTable;
    @FXML private TableColumn<Booking, String> filmColumn;
    @FXML private TableColumn<Booking, String> dateColumn;
    @FXML private TableColumn<Booking, String> seatColumn;
    @FXML private TableColumn<Booking, String> statusColumn;

    private final CollectionBooking collection = CollectionBooking.getInstance();

    @FXML
    public void initialize() {
        if (filmColumn != null) filmColumn.setCellValueFactory(new PropertyValueFactory<>("film"));
        if (dateColumn != null) dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        if (seatColumn != null) seatColumn.setCellValueFactory(new PropertyValueFactory<>("seat"));
        if (statusColumn != null) statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        if (myBookingsTable != null) myBookingsTable.setItems(collection.getBookingList());
    }

    @FXML
    void deleteSelectedBooking() {
        if (myBookingsTable == null) return;
        Booking selected = myBookingsTable.getSelectionModel().getSelectedItem();
        if (selected != null) collection.delete(selected);
    }

    @FXML
    void onHomePage(ActionEvent event) {
        try {
            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            currentStage.close();

            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ind1.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 620, 400);
            scene.getStylesheets().add(getClass().getResource("file.css").toExternalForm());

            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void goToBkngPage(ActionEvent event) {
        try {
            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            currentStage.close();

            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ind2.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 600, 400);
            scene.getStylesheets().add(getClass().getResource("file.css").toExternalForm());

            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
