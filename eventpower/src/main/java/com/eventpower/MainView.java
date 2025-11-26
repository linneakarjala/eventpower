package com.eventpower;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import org.springframework.stereotype.Component;

@Component
public class MainView {

    public Parent getView() {
        VBox root = new VBox(10);

        Label label = new Label("Hello world!");

        root.getChildren().add(label);

        return root;
    }
}