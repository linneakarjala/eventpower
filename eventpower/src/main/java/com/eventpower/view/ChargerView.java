package com.eventpower.view;

import com.eventpower.dto.ChargerDTO;
import com.eventpower.dto.EventDTO;
import com.eventpower.utils.ChargerApiClient;
import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ChargerView {
    private ViewCallback onBackButton = null;
    private ChargerCallback onChargerSelected = null;
    private ChargerApiClient chargerApiClient;
    private EventDTO event;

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

        loadChargers(cardsContainer, chargerApiClient.getCharger(event.getId()));

        centerPanel.getChildren().add(scrollPane);

        // Back button
        Button backButton = new Button("<- Back");
        backButton.setOnAction(e -> callBack());
        cardsContainer.getChildren().add(backButton);

        // Add sections to root layout
        root.setLeft(sidebar);
        root.setCenter(centerPanel);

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
}