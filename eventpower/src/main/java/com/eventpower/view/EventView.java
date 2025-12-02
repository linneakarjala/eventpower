package com.eventpower.view;

import com.eventpower.dto.EventDTO;
import com.eventpower.view.components.EventDetailCard;
import com.eventpower.view.interfaces.ViewCallback;
import javafx.application.HostServices;
import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import org.springframework.stereotype.Component;

@Component
public class EventView {
    private ViewCallback onBackButton = null;
    private ViewCallback onSearchChargers = null;
    private EventDTO event;
    private HostServices hostServices;

    public void setHostServices(HostServices hostServices) {
        this.hostServices = hostServices;
    }

    public void setOnBackButton(ViewCallback callback) {
        this.onBackButton = callback;
    }

    public void setOnSearchChargers(ViewCallback callback) {
        this.onSearchChargers = callback;
    }

    private void callBack() {
        if (onBackButton != null) {
            onBackButton.call();
        }
    }

    private void callSearchChargers() {
        if (onSearchChargers != null) {
            onSearchChargers.call();
        }
    }

    public Parent getEventView() {
        BorderPane root = new BorderPane();
        VBox sidebar = new VBox(15);

        // Sidebar setup
        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(369);
        sidebar.setStyle("-fx-background-color: EFE5CC;");

        Text subtitle = new Text("event info");
        subtitle.setFont(Font.font("Arial", FontWeight.MEDIUM, 14));
        sidebar.getChildren().add(subtitle);

        Text title = new Text("Event Charger Finder");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        Separator separator = new Separator();
        sidebar.getChildren().addAll(title, separator);

        VBox centerPanel = new VBox(20);
        centerPanel.setPadding(new Insets(20));
        centerPanel.setStyle("-fx-background-color: #F5F5F5;");

        // Event cards container with ScrollPane
        VBox cardsContainer = new VBox();
        cardsContainer.setSpacing(12);
        cardsContainer.setPadding(new Insets(20));
        ScrollPane scrollPane = new ScrollPane(cardsContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        centerPanel.getChildren().add(scrollPane);

        EventDetailCard eventCard = new EventDetailCard(this.event, this.hostServices);
        cardsContainer.getChildren().add(eventCard);

        // Back button
        Button backButton = new Button("<- Back");
        backButton.setOnAction(e -> callBack());
        cardsContainer.getChildren().add(backButton);

        // ChargerView button
        Button searchChargingLocations = new Button("Search Charging Locations ->");
        searchChargingLocations.setOnAction(e -> callSearchChargers());
        cardsContainer.getChildren().add(searchChargingLocations);

        // Add sections to root layout
        root.setLeft(sidebar);
        root.setCenter(centerPanel);

        return root;
    }

    public void setEvent(EventDTO event) {
        this.event = event;
    }

    public EventDTO getCurrentEvent() {
        return this.event;
    }
}