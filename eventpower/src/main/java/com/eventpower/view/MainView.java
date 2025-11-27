package com.eventpower.view;

import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import org.springframework.stereotype.Component;
import com.eventpower.dto.EventDTO;
import java.util.ArrayList;
import java.util.List;

@Component
public class MainView {
    private EventCallback onEventSelected = null;

    public void setOnEventSelected(EventCallback callback) {
        this.onEventSelected = callback;
    }

    private void callEventSelected(EventDTO event) {
        if (onEventSelected != null) {
            onEventSelected.call(event);
        }
    }

    public Parent getView() {
        BorderPane root = new BorderPane();
        VBox sidebar = new VBox(15);
        SearchBar searchBar = new SearchBar();

        // Sidebar setup
        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(369);
        sidebar.setStyle("-fx-background-color: #EFE5CC;");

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

        // Create mock events
        List<EventDTO> mockEvents = createMockEvents();

        if (!mockEvents.isEmpty()) {
            // Create cards for each event
            for (EventDTO event : mockEvents) {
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

        return root;
    }

    private EventCard createEventCard(EventDTO event) {
        EventCard card = new EventCard(event);
        card.setOnMouseClicked(e -> callEventSelected(event));
        return card;
    }

    private List<EventDTO> createMockEvents() {
        List<EventDTO> events = new ArrayList<>();

        events.add(new EventDTO(
                "Taylor Swift",
                "29.10.2025",
                "Sweden",
                "Stockholm",
                "Music",
                "Pop",
                "€25.00 - €85.00",
                "Lorem Ipsum",
                "https://www.ticketmaster.fi/event/taylor-swift",
                "facebook.com/taylor-swift",
                61.4978f,
                23.7610f
        ));

        events.add(new EventDTO(
                "JVG - Helsingin jäähalli",
                "29.10.2025",
                "Finland",
                "Helsinki",
                "Music",
                "Pop",
                "€25.00 - €85.00",
                "Lorem Ipsum",
                "https://www.ticketmaster.fi/event/jvg",
                "facebook.com/jvg",
                61.4978f,
                23.7610f
        ));

        events.add(new EventDTO(
                "Wicked - Apollo Victoria Theatre",
                "29.10.2025",
                "United Kingdom",
                "London",
                "Musical",
                "Pop",
                "€25.00 - €85.00",
                "Lorem Ipsum",
                "https://www.ticketmaster.fi/event/wicked",
                "facebook.com/wicked",
                61.4978f,
                23.7610f
        ));

        return events;
    }
}