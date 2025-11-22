package eventpower.view;

import eventpower.entity.Event;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class EventCard extends VBox {

    private final Event event;

    public EventCard(Event event) {
        this.event = event;

        this.setSpacing(12);
        this.setPadding(new Insets(15));
        this.setAlignment(Pos.TOP_LEFT);
        this.setStyle("-fx-background-color: white; " +
                "-fx-border-color: #d6d3d1; " +
                "-fx-border-width: 1; " +
                "-fx-border-radius: 8; " +
                "-fx-background-radius: 8; ");
        this.setPrefWidth(730);
        this.setMaxWidth(730);

        // Extract only what you need
        String eventName = event.getName();
        String eventDate = event.getTime();

        Label nameLabel = new Label(eventName);
        nameLabel.setFont(Font.font("System", FontWeight.BOLD, 15));
        nameLabel.setStyle("-fx-text-fill: #212121;");
        nameLabel.setWrapText(true);
        nameLabel.setMaxWidth(250);

        Label dateLabel = new Label(eventDate);
        dateLabel.setFont(Font.font("System", FontWeight.NORMAL, 13));
        dateLabel.setStyle("-fx-text-fill: #757575;");

        this.getChildren().addAll(nameLabel, dateLabel);
    }

    public Event getEvent() {
        return event;
    }
}
