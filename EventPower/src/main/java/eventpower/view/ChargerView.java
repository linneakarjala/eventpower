package eventpower.view;

import eventpower.controller.HandleChargerData;
import eventpower.model.Charger;
import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import eventpower.utils.FetchData;
import eventpower.controller.HandleEventData;
import eventpower.model.Event;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Properties;
import com.gluonhq.attach.position.Position;
import com.gluonhq.attach.position.PositionService;
import com.gluonhq.attach.util.Platform;
import com.gluonhq.attach.util.Services;
import com.gluonhq.maps.MapLayer;
import com.gluonhq.maps.MapPoint;
import com.gluonhq.maps.MapView;
import javafx.application.Application;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;


public class ChargerView extends Application {

    private MapPoint mapPoint;

    private ViewCallback onBackButton = null;
    private ChargerCallBack onChargerSelected = null;
    private Event event;

    public void setOnBackButton(ViewCallback callback) {
        this.onBackButton = callback;
    }

    public void setOnChargerSelected(ChargerCallBack callback) {
        this.onChargerSelected = callback;
    }

    private void callChargerSelected(Charger charger) {
        if (onChargerSelected != null) {
            onChargerSelected.call(charger);
        }
    }
    private void callBack() {
        if (onBackButton != null) {
            onBackButton.call();
        }
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    @Override
    public void start(Stage stage) {


        VBox mapbox = new VBox(20);

        MapView mapView = new MapView();
        mapView.setPrefSize(960, 400);
        VBox.setVgrow(mapView, Priority.ALWAYS);
        mapView.setZoom(5);
        mapView.addLayer(positionLayer());
        mapbox.setPrefSize(960.d, 960.d);
        mapbox.setMinSize(960, 960);

        BorderPane root = new BorderPane();
        VBox sidebar = new VBox(15);
        SearchBar searchBar = new SearchBar();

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
        centerPanel.getChildren().add(searchBar);
        centerPanel.setPrefWidth(640);


        VBox rightPanel = new VBox();
        rightPanel.setPadding(new Insets(20));
        rightPanel.setStyle("-fx-background-color: #F5F5F5;");
        rightPanel.getChildren().add(mapbox);
        rightPanel.setPrefWidth(960);

        // Event cards container with ScrollPane
        VBox cardsContainer = new VBox();
        cardsContainer.setSpacing(12);
        cardsContainer.setPadding(new Insets(20));
        ScrollPane scrollPane = new ScrollPane(cardsContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        mapbox.getChildren().add(mapView);
        mapbox.setPrefSize(300.d, 500.d);

        // Load API key
        var props = new Properties();
        var envFile = Paths.get(System.getProperty("user.dir"), ".env");
        try (var inputStream = Files.newInputStream(envFile)) {
            props.load(inputStream);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load .env file", e);
        }
        String openChargeMapKey = props.getProperty("OPEN_CHARGE_MAP_KEY");

        // Fetch charger info from OpenChargeMap
        String url = "https://api.openchargemap.io/v3/poi/?output=json" +
                "&countrycode=FI" +
                "&maxresults=10" +
                "&key=" + openChargeMapKey +
                "&latitude=" + event.getLatitude() +
                "&longitude=" + event.getLongitude() +
                "&distanceunit=km" +
                "&distance=10" +
                "&levelid=" +
                "&compact=false";
        FetchData fetcher = new FetchData();
        String chargerData = fetcher.fetch(url);

        // Parse charger data
        HandleChargerData handler = new HandleChargerData();
        List<Charger> chargers = handler.parseChargerData(chargerData);

        if (!chargers.isEmpty()) {

            // Create cards for each charger
            for (Charger charger : chargers) {
                ChargerCard chargerCard = createChargerCard(charger);
                cardsContainer.getChildren().add(chargerCard);
            }
        } else {
            // Show error message in UI
            Label errorLabel = new Label("No events found");
            errorLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #666;");
            cardsContainer.getChildren().add(errorLabel);
        }

        centerPanel.getChildren().add(scrollPane);

        // Back button
        Button backButton = new Button("<- Back");
        backButton.setOnAction(e -> callBack());
        cardsContainer.getChildren().add(backButton);

        // Add sections to root layout
        root.setLeft(sidebar);
        root.setCenter(centerPanel);
        root.setRight(rightPanel);

        // Scene setup
        Scene scene = new Scene(root, 1920, 1080);
        stage.setTitle("EventPower");
        stage.setScene(scene);
        stage.show();
    }

    private ChargerCard createChargerCard(Charger charger) {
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

    public static void main(String[] args) {
        launch();
    }
}