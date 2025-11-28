package com.eventpower.view;

import com.eventpower.dto.EventDTO;
import com.eventpower.service.EventService;
import com.eventpower.utils.EventApiClient;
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
    private EventApiClient eventApiClient;

    public MainView(EventApiClient eventApiClient) {
        this.eventApiClient = eventApiClient;
    }

    public void setOnEventSelected(EventCallback callback) {
        this.onEventSelected = callback;
    }

    private void callEventSelected(EventDTO event) {
        if (onEventSelected != null) {
            onEventSelected.call(event);
        }
    }

    public Parent getMainView() {
        BorderPane root = new BorderPane();
        VBox sidebar = new VBox(15);
        SearchBar searchBar = new SearchBar(eventApiClient);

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

        loadEvents(cardsContainer, eventApiClient.getSuggestedEvents());

        searchBar.setOnSearch(results -> {
            loadEvents(cardsContainer, results);
        });

        centerPanel.getChildren().add(scrollPane);

        // Add sections to root layout
        root.setLeft(sidebar);
        root.setCenter(centerPanel);

        return root;
    }

    private void loadEvents(VBox cardsContainer, List<EventDTO> events) {
        cardsContainer.getChildren().clear();
        if (!events.isEmpty()) {
            // Create cards for each event
            for (EventDTO event : events) {
                EventCard eventCard = createEventCard(event);
                cardsContainer.getChildren().add(eventCard);
            }
        } else {
            // Show error message in UI
            Label errorLabel = new Label("No events found");
            errorLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #666;");
            cardsContainer.getChildren().add(errorLabel);
        }
    }

    private EventCard createEventCard(EventDTO event) {
        EventCard card = new EventCard(event);
        card.setOnMouseClicked(e -> callEventSelected(event));
        return card;
    }
}