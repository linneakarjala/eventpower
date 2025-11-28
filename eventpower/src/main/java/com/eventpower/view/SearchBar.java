package com.eventpower.view;

import com.eventpower.dto.EventDTO;
import com.eventpower.utils.EventApiClient;
import javafx.event.ActionEvent;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.util.List;

public class SearchBar extends TextField {
    private final EventApiClient eventApiClient;
    private SearchCallback onSearch;

    public SearchBar(EventApiClient eventApiClient) {
        this.eventApiClient = eventApiClient;
        this.setPromptText("Search for events...");
        this.setPrefWidth(600);
        this.setStyle("-fx-background-color: white; " +
                "-fx-padding: 14 12;" +
                "-fx-border-color: #d6d3d1; " +
                "-fx-border-width: 1; " +
                "-fx-border-radius: 8; " +
                "-fx-background-radius: 8; ");
        this.setOnKeyPressed(this::handleKeyPress);
    }

    private void handleKeyPress(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            submit();
        }
    }

    public void submit() {
        String searchQuery = this.getText().trim();

        if (!searchQuery.isEmpty()) {
            try {
                List<EventDTO> results = eventApiClient.getEventsByKeyword(searchQuery);

                if (onSearch != null) {
                    onSearch.onSearchResults(results);
                }
            } catch(Exception e) {
                System.err.println("Search failed: " + e.getMessage());
            }
        }
    }

    public void setOnSearch(SearchCallback callback) {
        this.onSearch = callback;
    }

    @FunctionalInterface
    public interface SearchCallback {
        void onSearchResults(List<EventDTO> results);
    }
}
