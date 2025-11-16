package eventpower.view;

import eventpower.view.EventCard;
import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.Group;

import java.io.FileInputStream;

public class MainView extends Application {

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();

        // Create layout
        HBox hbox = new HBox(20);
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
        sidebar.getChildren().add(title);

        VBox centerPanel = new VBox(20);
        centerPanel.setPadding(new Insets(20));
        centerPanel.setStyle("-fx-background-color: #F5F5F5;");
        // Event cards container
        VBox cardsContainer = new VBox();
        cardsContainer.setSpacing(12);
        cardsContainer.setPadding(new Insets(20));

        EventCard card1 = new EventCard("Taylor Swift - Avicii Arena", "29.10.2025");
        EventCard card2 = new EventCard("JVG - Helsingin jäähalli", "29.10.2025");
        EventCard card3 = new EventCard("Wicked - Apollo Victoria Theatre", "29.10.2025");

        cardsContainer.getChildren().addAll(card1, card2, card3);

        centerPanel.getChildren().add(cardsContainer);

        // Add sections to root layout
        root.setTop(hbox);
        root.setLeft(sidebar);
        root.setCenter(centerPanel);

        // Scene setup
        Scene scene = new Scene(root, 950, 600);
        stage.setTitle("EventPower");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
