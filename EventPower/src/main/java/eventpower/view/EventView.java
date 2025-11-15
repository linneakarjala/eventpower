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

public class EventView extends Application {

    @Override
    public void start(Stage stage) {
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

        // Add sections to root layout
        root.setLeft(sidebar);
        root.setCenter(centerPanel);

        // Scene setup
        Scene scene = new Scene(root, 950, 600);
        stage.setTitle("EventPower");
        stage.setScene(scene);
        stage.show();

        Event sampleEvent = new Event();
        sampleEvent.setName("Taylor Swift - Avicii Arena");
        sampleEvent.setTime("29.10.2025");
        sampleEvent.setCity("Stockholm");
        sampleEvent.setCountry("Sweden");
        sampleEvent.setVenueName("Avicii Arena");
        sampleEvent.setSegment("Music");
        sampleEvent.setGenre("Pop");
        sampleEvent.setDescription("Wow");
        sampleEvent.setEventUrl("https://example.com");
        sampleEvent.setExternalLinks("https://example.com");

        EventDetailCard eventCard = new EventDetailCard(sampleEvent);
        cardsContainer.getChildren().add(eventCard);
    }

    private EventDetailCard createEventDetailCard(Event event) {
        return new EventDetailCard(event);
    }


    public static void main(String[] args) {
        launch();
    }
}