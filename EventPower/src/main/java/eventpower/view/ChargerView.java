package eventpower.view;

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
import eventpower.entity.Charger;
import eventpower.entity.Event;
import eventpower.service.implementation.HandleChargerDataImpl;
import eventpower.service.implementation.HandleEventDataImpl;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Properties;

public class ChargerView extends Application {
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
        BorderPane root = new BorderPane();
        VBox sidebar = new VBox(15);
        SearchBar searchBar = new SearchBar();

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
        centerPanel.getChildren().add(searchBar);

        // Event cards container with ScrollPane
        VBox cardsContainer = new VBox();
        cardsContainer.setSpacing(12);
        cardsContainer.setPadding(new Insets(20));
        ScrollPane scrollPane = new ScrollPane(cardsContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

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
        HandleChargerDataImpl handler = new HandleChargerDataImpl();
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

        // Scene setup
        Scene scene = new Scene(root, 950, 600);
        stage.setTitle("EventPower");
        stage.setScene(scene);
        stage.show();
    }

    private ChargerCard createChargerCard(Charger charger) {
        ChargerCard card = new ChargerCard(charger);

        card.setOnMouseClicked(e -> callChargerSelected(charger));

        return card;
    }

    public static void main(String[] args) {
        launch();
    }
}