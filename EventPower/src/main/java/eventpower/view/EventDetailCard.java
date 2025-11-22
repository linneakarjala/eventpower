package eventpower.view;

import eventpower.entity.Event;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class EventDetailCard extends VBox {

    private final Event event;

    public EventDetailCard(Event event) {
        this.event = event;

        this.setSpacing(12);
        this.setPadding(new Insets(15));
        this.setAlignment(Pos.TOP_LEFT);
        this.setStyle("-fx-background-color: white; " +
                "-fx-border-color: #d6d3d1; " +
                "-fx-border-width: 1; " +
                "-fx-border-radius: 8; " +
                "-fx-background-radius: 8; ");
        this.setPrefWidth(930);
        this.setMaxWidth(930);
        this.setPrefHeight(930);
        this.setMaxHeight(930);

        // Extract only what you need
        String eventName = event.getName();
        String eventDate = event.getTime();
        String priceRange = event.getPriceRange();
        String eventDescription = event.getDescription();
        String ticketMasterURL = event.getEventURL();

        Label nameLabel = new Label(eventName);
        nameLabel.setFont(Font.font("System", FontWeight.BOLD, 15));
        nameLabel.setStyle("-fx-text-fill: #212121;");
        nameLabel.setWrapText(true);
        nameLabel.setMaxWidth(250);

        Label dateLabel = new Label(eventDate);
        dateLabel.setFont(Font.font("System", FontWeight.BOLD, 15));
        dateLabel.setStyle("-fx-text-fill: #212121;");
        dateLabel.setWrapText(true);
        dateLabel.setMaxWidth(250);

        Label priceLabel = new Label(priceRange);
        priceLabel.setFont(Font.font("System", FontWeight.BOLD, 15));
        priceLabel.setStyle("-fx-text-fill: #212121;");
        priceLabel.setWrapText(true);
        priceLabel.setMaxWidth(250);

        Label descriptionLabel = new Label(eventDescription);
        descriptionLabel.setFont(Font.font("System", FontWeight.BOLD, 15));
        descriptionLabel.setStyle("-fx-text-fill: #212121;");
        descriptionLabel.setWrapText(true);
        descriptionLabel.setMaxWidth(250);

        Label ticketMasterURLLabel = new Label(ticketMasterURL);
        ticketMasterURLLabel.setFont(Font.font("System", FontWeight.BOLD, 15));
        ticketMasterURLLabel.setStyle("-fx-text-fill: #212121;");
        ticketMasterURLLabel.setWrapText(true);
        ticketMasterURLLabel.setMaxWidth(250);

        this.getChildren().addAll(nameLabel, dateLabel, priceLabel, descriptionLabel, ticketMasterURLLabel);
    }
}
