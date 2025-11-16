package eventpower;

import eventpower.controller.Presenter;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        Presenter presenter = new Presenter(primaryStage);
        presenter.showMainView();
    }

    public static void main(String[] args) {
        launch(args);
    }
}