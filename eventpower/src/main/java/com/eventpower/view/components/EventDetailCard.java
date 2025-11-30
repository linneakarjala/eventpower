package com.eventpower.view.components;

import com.eventpower.dto.EventDTO;
import javafx.application.HostServices;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class EventDetailCard extends VBox {

    public EventDetailCard(EventDTO event, HostServices hostServices) {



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
        this.setPrefHeight(600);
        this.setMaxHeight(600);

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

        Label priceLabel = new Label("Price Range: " + priceRange);
        priceLabel.setFont(Font.font("System", FontWeight.BOLD, 15));
        priceLabel.setStyle("-fx-text-fill: #212121;");
        priceLabel.setWrapText(true);
        priceLabel.setMaxWidth(250);

        Label descriptionLabel = new Label("Description: " + eventDescription);
        descriptionLabel.setFont(Font.font("System", FontWeight.BOLD, 15));
        descriptionLabel.setStyle("-fx-text-fill: #212121;");
        descriptionLabel.setWrapText(true);
        descriptionLabel.setMaxWidth(250);

        Hyperlink ticketMasterURLLabel = new Hyperlink(ticketMasterURL);
        ticketMasterURLLabel.setFont(Font.font("System", FontWeight.BOLD, 15));
        ticketMasterURLLabel.setStyle("-fx-text-fill: #212121;");
        ticketMasterURLLabel.setWrapText(true);
        ticketMasterURLLabel.setMaxWidth(250);

        ImageView imageView = new ImageView();
        imageView.setFitHeight(400);
        imageView.setFitWidth(400);
        imageView.setImage(new Image(event.getImage()));
        imageView.setPreserveRatio(false);
        imageView.setSmooth(true);

        // Wrap ImageView in StackPane to properly clip all corners
        StackPane imageContainer = new StackPane(imageView);
        imageContainer.setPrefSize(400, 400);
        imageContainer.setMaxSize(400, 400);
        imageContainer.setStyle("-fx-border-radius: 15; " + "-fx-background-radius: 15; ");
        
        // Apply rounded clipping to the container
        javafx.scene.shape.Rectangle clip = new javafx.scene.shape.Rectangle(400, 400);
        clip.setArcWidth(16);
        clip.setArcHeight(16);
        imageContainer.setClip(clip);

        this.getChildren().addAll(nameLabel, dateLabel, imageContainer, priceLabel, descriptionLabel, ticketMasterURLLabel);

        ticketMasterURLLabel.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                hostServices.showDocument(ticketMasterURL);
            }
        });
    }
}
