package com.eventpower.view;

import com.eventpower.dto.ChargerDTO;
import com.eventpower.dto.EventDTO;
import com.eventpower.utils.ChargerApiClient;

import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import org.springframework.stereotype.Component;

// Mapbox imports
import com.gluonhq.attach.position.Position;
import com.gluonhq.attach.position.PositionService;
import com.gluonhq.attach.util.Platform;
import com.gluonhq.attach.util.Services;
import com.gluonhq.maps.MapLayer;
import com.gluonhq.maps.MapPoint;
import com.gluonhq.maps.MapView;
import javafx.application.Application;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;



import java.util.List;

@Component
public class ChargerView {
    private ViewCallback onBackButton = null;
    private ChargerCallback onChargerSelected = null;
    private ChargerApiClient chargerApiClient;
    private EventDTO event;
    private MapPoint mapPoint;

    public ChargerView(ChargerApiClient chargerApiClient) {
        this.chargerApiClient = chargerApiClient;
    }

    public void setOnBackButton(ViewCallback callback) {
        this.onBackButton = callback;
    }
    private void callChargerSelected(ChargerDTO charger) {
        if (onChargerSelected != null) {
            onChargerSelected.call(charger);
        }
    }
    private void callBack() {
        if (onBackButton != null) {
            onBackButton.call();
        }
    }

    public void setEvent(EventDTO event) {
        this.event = event;
    }

    public Parent getChargerView() {
        BorderPane root = new BorderPane();
        VBox sidebar = new VBox(15);

        // Mapbox 
        VBox mapbox = new VBox(20);

        MapView mapView = new MapView();
        mapView.setPrefSize(600, 650);
        VBox.setVgrow(mapView, Priority.ALWAYS);

        mapView.setZoom(5);
        mapView.addLayer(positionLayer());
        mapbox.setPrefSize(600.d, 650.d);
        mapbox.setMinSize(600, 650);


        // Sidebar setup
        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(320);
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
        centerPanel.setPrefWidth(640);


        VBox rightPanel = new VBox();
        rightPanel.setPadding(new Insets(20));
        rightPanel.setStyle("-fx-background-color: #F5F5F5;");
        rightPanel.getChildren().add(mapbox);
        rightPanel.setPrefWidth(600);

        // Event cards container with ScrollPane
        VBox cardsContainer = new VBox();
        cardsContainer.setSpacing(12);
        cardsContainer.setPadding(new Insets(20));
        ScrollPane scrollPane = new ScrollPane(cardsContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        mapbox.getChildren().add(mapView);
        mapbox.setPrefSize(300.d, 500.d);


        loadChargers(cardsContainer, chargerApiClient.getCharger(event.getId()));

        centerPanel.getChildren().add(scrollPane);

        // Back button
        Button backButton = new Button("<- Back");
        backButton.setOnAction(e -> callBack());
        cardsContainer.getChildren().add(backButton);

        // Add sections to root layout
        root.setLeft(sidebar);
        root.setCenter(centerPanel);

        root.setMaxWidth(600);
        root.setRight(rightPanel);

        return root;
    }
    private void loadChargers(VBox cardsContainer, List<ChargerDTO> chargers) {
        cardsContainer.getChildren().clear();
        if (!chargers.isEmpty()) {
            // Create cards for each event
            for (ChargerDTO charger : chargers) {
                ChargerCard chargerCard = createChargerCard(charger);
                cardsContainer.getChildren().add(chargerCard);
            }
        } else {
            // Show error message in UI
            Label errorLabel = new Label("No events found");
            errorLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #666;");
            cardsContainer.getChildren().add(errorLabel);
        }
    }

    private ChargerCard createChargerCard(ChargerDTO charger) {
        ChargerCard card = new ChargerCard(charger);

        card.setOnMouseClicked(e -> callChargerSelected(charger));

        return card;
    }

    private MapLayer positionLayer() {
        return Services.get(PositionService.class)
                .map(positionService -> {
                    positionService.start();

                    ReadOnlyObjectProperty<Position> positionProperty = positionService.positionProperty();
                    Position position = positionProperty.get();
                    if (position == null) {
                        position = new Position(50., 4.);
                    }
                    mapPoint = new MapPoint(position.getLatitude(), position.getLongitude());

                    PoiLayer answer = new PoiLayer();
                    answer.addPoint(mapPoint, new Circle(7, Color.RED));

                    positionProperty.addListener(e -> {
                        Position pos = positionProperty.get();
                        mapPoint.update(pos.getLatitude(), pos.getLongitude());
                    });
                    return answer;
                })
                .orElseGet(() -> {
                    PoiLayer answer = new PoiLayer();
                    mapPoint = new MapPoint(50., 4.);
                    answer.addPoint(mapPoint, new Circle(7, Color.RED));
                    return answer;
                });
    }

}