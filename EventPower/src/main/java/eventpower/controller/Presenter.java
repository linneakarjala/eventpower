package eventpower.controller;

import eventpower.entity.Charger;
import eventpower.entity.Event;
import eventpower.view.ChargerView;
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
        eventView.setOnSearchChargers(() -> showChargerView(event));

        eventView.start(mainStage, event);
    }

    public void showChargerView(Event event) {
        ChargerView chargerView = new ChargerView();
        chargerView.setEvent(event);

        // Set callback for back button
        chargerView.setOnBackButton(() -> showEventView(event));
        chargerView.start(mainStage);
    }
}