package com.eventpower.view;

import javafx.scene.control.TextField;

public class SearchBar extends TextField {

    public SearchBar() {
        this.setPromptText("Search for events...");
        this.setPrefWidth(600);
        this.setStyle("-fx-background-color: white; " +
                "-fx-padding: 14 12;" +
                "-fx-border-color: #d6d3d1; " +
                "-fx-border-width: 1; " +
                "-fx-border-radius: 8; " +
                "-fx-background-radius: 8; ");
    }
}
