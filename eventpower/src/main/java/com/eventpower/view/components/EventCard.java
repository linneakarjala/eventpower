package com.eventpower.view.components;

import com.eventpower.dto.EventDTO;
import com.eventpower.utils.EventApiClient;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class EventCard extends VBox {

    private final EventDTO event;
    private final Button favoriteButton;
    private boolean isFavorite = false;
    private EventApiClient eventApiClient;
    private Runnable onFavoriteChanged;

    public EventCard(EventDTO event, EventApiClient eventApiClient) {
        this.event = event;
        this.eventApiClient = eventApiClient;

        // Initialize favorite state from the event
        this.isFavorite = event.getIsFavorite() != null ? event.getIsFavorite() : false;

        this.setSpacing(12);
        this.setPadding(new Insets(15));
        this.setAlignment(Pos.TOP_LEFT);
        this.setStyle("-fx-background-color: white; " +
                "-fx-border-color: #d6d3d1; " +
                "-fx-border-width: 1; " +
                "-fx-border-radius: 8; " +
                "-fx-background-radius: 8; ");
        this.setPrefWidth(730);
        this.setMaxWidth(730);

        // Extract event details
        String eventName = event.getName();
        String eventDate = event.getTime();

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);

        Label nameLabel = new Label(eventName);
        nameLabel.setFont(Font.font("System", FontWeight.BOLD, 15));
        nameLabel.setStyle("-fx-text-fill: #212121;");
        nameLabel.setWrapText(true);
        nameLabel.setMaxWidth(640);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        favoriteButton = new Button(isFavorite ? "★" : "☆");
        favoriteButton.setFont(Font.font("System", 32));
        favoriteButton.setStyle("-fx-background-color: transparent; ");

        favoriteButton.setOnMouseEntered(e ->
                favoriteButton.setStyle("-fx-background-color: #e7e5e4; ")
        );

        favoriteButton.setOnMouseExited(e ->
                favoriteButton.setStyle("-fx-background-color: transparent; ")
        );

        favoriteButton.setOnAction(e -> toggleFavorite());

        header.getChildren().addAll(nameLabel, spacer, favoriteButton);

        Label dateLabel = new Label(eventDate);
        dateLabel.setFont(Font.font("System", FontWeight.NORMAL, 13));
        dateLabel.setStyle("-fx-text-fill: #757575;");

        this.getChildren().addAll(header, dateLabel);
    }

    public void setOnFavoriteChanged(Runnable callback) {
        this.onFavoriteChanged = callback;
    }

    private void toggleFavorite() {
        isFavorite = !isFavorite;
        favoriteButton.setText(isFavorite ? "★" : "☆");

        try {
            eventApiClient.favoriteEvent(event.getId());
            event.setIsFavorite(isFavorite);

            // Notify that favorites have changed
            if (onFavoriteChanged != null) {
                onFavoriteChanged.run();
            }
        } catch (Exception e) {
            isFavorite = !isFavorite;
            favoriteButton.setText(isFavorite ? "★" : "☆");
            System.err.println("Failed to favorite event: " + e.getMessage());
        }
    }

    public EventDTO getEvent() {
        return event;
    }
}