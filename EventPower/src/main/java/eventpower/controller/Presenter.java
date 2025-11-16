package eventpower.controller;

import eventpower.model.Event;
import eventpower.view.EventView;
import eventpower.view.MainView;
import javafx.stage.Stage;

public class Presenter {
    private Stage mainStage;

    public Presenter(Stage stage) {
        this.mainStage = stage;
    }

    public void showMainView() {
        MainView mainView = new MainView();

        // Set callback for when an event card is clicked
        mainView.setOnEventSelected(this::showEventView);

        mainView.start(mainStage);
    }

    public void showEventView(Event event) {
        EventView eventView = new EventView();

        // Set callback for back button
        eventView.setOnBackButton(this::showMainView);

        eventView.start(mainStage, event);
    }
}