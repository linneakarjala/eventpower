package com.eventpower.view;

import com.eventpower.dto.ChargerDTO;
import com.eventpower.dto.EventDTO;
import com.eventpower.utils.ChargerApiClient;

import com.eventpower.view.components.ChargerCard;
import com.eventpower.view.components.PoiLayer;
import com.eventpower.view.interfaces.ChargerCallback;
import com.eventpower.view.interfaces.ViewCallback;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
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
import com.gluonhq.attach.util.Services;
import com.gluonhq.maps.MapLayer;
import com.gluonhq.maps.MapPoint;
import com.gluonhq.maps.MapView;
import javafx.scene.shape.Circle;

import java.util.List;

@Component
public class ChargerView {
    private ViewCallback onBackButton = null;
    private ChargerCallback onChargerSelected = null;
    private ChargerApiClient chargerApiClient;
    private EventDTO event;
    private MapPoint mapPoint;
    private Float selectedDistance;
    private PoiLayer poiLayer;
    private javafx.scene.control.Button backButton;
    private Label eventLocationErrorLabel;

    private boolean isValidCoordinate(Float lat, Float lon) {
        if (lat == null || lon == null) return false;
        // reject obvious invalid defaults like 0,0 and out-of-range values
        if (lat == 0.0f && lon == 0.0f) return false;
        if (lat < -90.0f || lat > 90.0f) return false;
        if (lon < -180.0f || lon > 180.0f) return false;
        return true;
    }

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

        // If we have an event with valid coordinates, center the map there and zoom in.
        if (this.event != null && isValidCoordinate(this.event.getLatitude(), this.event.getLongitude())) {
            MapPoint eventPoint = new MapPoint(this.event.getLatitude(), this.event.getLongitude());
            mapView.setCenter(eventPoint);
            mapView.setZoom(13);
        } else {
            // default center and zoom (Finland)
            mapView.setCenter(new MapPoint(64.64328, 27.04735));
            mapView.setZoom(5);
        }

        // Add the layer that shows the current position / POIs
        mapView.addLayer(positionLayer());
        mapbox.setPrefSize(600.d, 650.d);
        mapbox.setMinSize(600, 650);
        // Round the map container corners using a clipped Rectangle
        mapbox.setStyle("-fx-border-radius: 8; -fx-background-radius: 8;");
        javafx.scene.shape.Rectangle clip = new javafx.scene.shape.Rectangle(600, 650);
        clip.setArcWidth(16);
        clip.setArcHeight(16);
        mapbox.setClip(clip);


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

        MenuButton m = new MenuButton("Select Distance");
        MenuItem m1 = new MenuItem("0.5");
        MenuItem m2 = new MenuItem("1.0");
        MenuItem m3 = new MenuItem("1.5");
        MenuItem m4 = new MenuItem("2.0");
        MenuItem m5 = new MenuItem("2.5");
        MenuItem m6 = new MenuItem("3.0");

        m.getItems().add(m1);
        m.getItems().add(m2);
        m.getItems().add(m3);
        m.getItems().add(m4);
        m.getItems().add(m5);
        m.getItems().add(m6);

        // Event cards container with ScrollPane
        VBox cardsContainer = new VBox();
        cardsContainer.setSpacing(12);
        cardsContainer.setPadding(new Insets(20));

        // label to display the selected menuitem
        Label distanceLabel = new Label("default menuitem selected");

        // create action event
        EventHandler<ActionEvent> menuEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e)
            {
                String distanceText = ((MenuItem)e.getSource()).getText();
                selectedDistance = Float.parseFloat(distanceText);
                distanceLabel.setText(distanceText + " km selected");

                List<ChargerDTO> chargers = chargerApiClient.fetchChargersByDistance(event.getId(), selectedDistance);
                loadChargers(cardsContainer, chargers);
            }
        };

        // Add action events to the menuitems
        m1.setOnAction(menuEvent);
        m2.setOnAction(menuEvent);
        m3.setOnAction(menuEvent);
        m4.setOnAction(menuEvent);
        m5.setOnAction(menuEvent);
        m6.setOnAction(menuEvent);

        centerPanel.getChildren().addAll(distanceLabel, m);


        ScrollPane scrollPane = new ScrollPane(cardsContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        mapbox.getChildren().add(mapView);
        mapbox.setPrefSize(300.d, 500.d);

        // create back button once and keep as field so it can be re-attached after loadChargers clears the container
        backButton = new javafx.scene.control.Button("<- Back");
        backButton.setOnAction(e -> callBack());

        // initialize event location error label (will be added to cards container by loadChargers)
        eventLocationErrorLabel = new Label();
        eventLocationErrorLabel.setFont(Font.font("System", FontWeight.NORMAL, 16));
        eventLocationErrorLabel.setStyle("-fx-text-fill: #b00020;");
        if (this.event != null && !isValidCoordinate(this.event.getLatitude(), this.event.getLongitude())) {
            eventLocationErrorLabel.setText("Invalid event location — map is not centered.");
            eventLocationErrorLabel.setVisible(true);
        } else {
            eventLocationErrorLabel.setVisible(false);
        }

        loadChargers(cardsContainer, chargerApiClient.getCharger(event.getId()));

        centerPanel.getChildren().add(scrollPane);

        // Back button is added inside loadChargers so it remains after reloading

        // Add sections to root layout
        root.setLeft(sidebar);
        root.setCenter(centerPanel);

        root.setMaxWidth(600);
        root.setRight(rightPanel);

        return root;
    }


    private void loadChargers(VBox cardsContainer, List<ChargerDTO> chargers) {
        cardsContainer.getChildren().clear();
        // Remove old charger markers from map before adding new ones
        removeChargerMarkers();
        // If event location is invalid, show the error label at top of cards
        if (eventLocationErrorLabel != null && eventLocationErrorLabel.isVisible()) {
            cardsContainer.getChildren().add(eventLocationErrorLabel);
        }
        if (chargers != null && !chargers.isEmpty()) {
            // filter out chargers with invalid coordinates (e.g. 0,0)
            java.util.List<ChargerDTO> visible = new java.util.ArrayList<>();
            for (ChargerDTO charger : chargers) {
                if (isValidCoordinate(charger.getLatitude(), charger.getLongitude())) {
                    visible.add(charger);
                }
            }

            if (!visible.isEmpty()) {
                // Create cards for each visible charger
                for (ChargerDTO charger : visible) {
                    ChargerCard chargerCard = createChargerCard(charger);
                    cardsContainer.getChildren().add(chargerCard);
                }
                // Add markers for each visible charger to the map (if layer available)
                if (poiLayer != null) {
                    for (ChargerDTO charger : visible) {
                        try {
                            MapPoint p = new MapPoint(charger.getLatitude(), charger.getLongitude());
                            Circle icon = new Circle(6, Color.DODGERBLUE);
                            poiLayer.addPoint(p, icon);
                        } catch (Exception ex) {
                            // ignore malformed coordinates
                        }
                    }
                }
            } else {
                // No visible chargers after filtering (e.g. all were invalid coords)
                Label errorLabel = new Label("No charger found");
                errorLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #666;");
                cardsContainer.getChildren().add(errorLabel);
            }
            // re-attach back button so it's always available
            if (backButton != null && !cardsContainer.getChildren().contains(backButton)) {
                cardsContainer.getChildren().add(backButton);
            }
        } else {
            // Show error message in UI
            Label errorLabel = new Label("No charger found");
            errorLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #666;");
            cardsContainer.getChildren().add(errorLabel);
            // still add back button when no results
            if (backButton != null && !cardsContainer.getChildren().contains(backButton)) {
                cardsContainer.getChildren().add(backButton);
            }
        }
    }

    
    private void removeChargerMarkers() {
        if (poiLayer != null) {
            // Remove all charger markers but keep position and event markers
            poiLayer.removePointsByUserData("position", "event");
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
                    // store reference so we can add charger markers later
                    this.poiLayer = answer;
                    Circle positionIcon = new Circle(7, Color.RED);
                    positionIcon.setUserData("position");
                    answer.addPoint(mapPoint, positionIcon);

                    // If we have an event with valid coordinates, add a distinct event pin
                    if (this.event != null && isValidCoordinate(this.event.getLatitude(), this.event.getLongitude())) {
                        try {
                            MapPoint eventPoint = new MapPoint(this.event.getLatitude(), this.event.getLongitude());
                            Circle eventIcon = new Circle(10, Color.RED);
                            eventIcon.setUserData("event");
                            answer.addPoint(eventPoint, eventIcon);
                        } catch (Exception ex) {
                            // ignore invalid coordinates
                        }
                    }

                    positionProperty.addListener(e -> {
                        Position pos = positionProperty.get();
                        mapPoint.update(pos.getLatitude(), pos.getLongitude());
                    });
                    return answer;
                })
                .orElseGet(() -> {
                    PoiLayer answer = new PoiLayer();
                    this.poiLayer = answer;
                    // default center 
                    mapPoint = new MapPoint(64.64328, 27.04735);
                    // invisible position icon when no position service
                    Circle positionIcon = new Circle(0, Color.RED);
                    positionIcon.setUserData("position");
                    answer.addPoint(mapPoint, positionIcon);
                    // add event pin if available and valid
                    if (this.event != null && isValidCoordinate(this.event.getLatitude(), this.event.getLongitude())) {
                        try {
                            MapPoint eventPoint = new MapPoint(this.event.getLatitude(), this.event.getLongitude());
                            Circle eventIcon = new Circle(10, Color.RED);
                            eventIcon.setUserData("event");
                            answer.addPoint(eventPoint, eventIcon);
                        } catch (Exception ex) {
                            // ignore invalid coordinates
                        }
                    }
                    return answer;
                });
    }

}