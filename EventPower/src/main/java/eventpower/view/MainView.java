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
import eventpower.controller.HandleEventData;
import eventpower.model.Event;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Properties;

public class MainView extends Application {
    private EventCallback onEventSelected = null;

    public void setOnEventSelected(EventCallback callback) {
        this.onEventSelected = callback;
    }

    private void callEventSelected(Event event) {
        if (onEventSelected != null) {
            onEventSelected.call(event);
        }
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
        String ticketmasterKey = props.getProperty("TICKET_MASTER_API_KEY");

        // FEEDBACK: This is UI/frontend code. Should be separated from backend logic. Backend should only provide data via API, not handle UI rendering.
        // Hardcoded api call to fetch events
        // Fetch real events from Ticketmaster
        String url = "https://app.ticketmaster.com/discovery/v2/events?city=Tampere&countryCode=FI&apikey=" + ticketmasterKey;
        FetchData fetcher = new FetchData();
        String eventData = fetcher.fetch(url);

        // Parse events
        // FEEDBACK: Parsing logic should be moved to a service layer in backend. Views should only handle UI rendering. Views interact with controllers/services for data.
        HandleEventData handler = new HandleEventData();
        List<Event> events = handler.parseEventData(eventData);

        if (!events.isEmpty()) {
            // Create cards for each event
            for (Event event : events) {
                EventCard eventCard = createEventCard(event);
                cardsContainer.getChildren().add(eventCard);
            }
        } else {
            // Show error message in UI
            Label errorLabel = new Label("No events found");
            errorLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #666;");
            cardsContainer.getChildren().add(errorLabel);
        }

        centerPanel.getChildren().add(scrollPane);

        // Add sections to root layout
        root.setLeft(sidebar);
        root.setCenter(centerPanel);

        // Scene setup
        Scene scene = new Scene(root, 950, 600);
        stage.setTitle("EventPower");
        stage.setScene(scene);
        stage.show();
    }

    private EventCard createEventCard(Event event) {
        EventCard card = new EventCard(event);

        card.setOnMouseClicked(e -> callEventSelected(event));

        return card;
    }

    public static void main(String[] args) {
        launch();
    }
}