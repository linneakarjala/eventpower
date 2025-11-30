package com.eventpower.view.components;

import java.util.List;

import com.eventpower.dto.ChargerDTO;
import com.eventpower.dto.ConnectionDTO;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class ChargerCard extends VBox {

    private final ChargerDTO charger;

    public ChargerCard(ChargerDTO charger) {
        this.charger = charger;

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

        // Helper to format a field when unknown
        java.util.function.BiFunction<String, String, String> fmt = (field, value) -> {
            if (value == null || value.trim().isEmpty()) {
                return field + ": N/A";
            }
            if ("Unknown".equalsIgnoreCase(value.trim())) {
                return field + ": Unknown";
            }
            return field + ": " + value;
        };

        String Title = charger.getTitle();
        String Address  = charger.getAddress();
        String UsageCost = charger.getUsageCost();
        String UsageType = charger.getUsageType();
        Float DistanceFromEvent = charger.getDistanceFromEvent();
        List<ConnectionDTO> connections = charger.getConnections();

        Label titleLabel = new Label(Title == null ? "Unknown" : Title);
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 15));
        titleLabel.setStyle("-fx-text-fill: #212121;");
        titleLabel.setWrapText(true);
        titleLabel.setMaxWidth(250);

        Label addressLabel = new Label(fmt.apply("Address", Address));
        addressLabel.setFont(Font.font("System", FontWeight.NORMAL, 13));
        addressLabel.setStyle("-fx-text-fill: #757575;");

        Label usageCostLabel = new Label(fmt.apply("Usage cost", UsageCost));
        usageCostLabel.setFont(Font.font("System", FontWeight.NORMAL, 13));
        usageCostLabel.setStyle("-fx-text-fill: #757575;");

        Label usageTypeLabel = new Label(fmt.apply("Usage type", UsageType));
        usageTypeLabel.setFont(Font.font("System", FontWeight.NORMAL, 13));
        usageTypeLabel.setStyle("-fx-text-fill: #757575;");

        String distanceText;
        if (DistanceFromEvent == null | DistanceFromEvent == 0) {
            distanceText = "Distance: N/A";
        } else {
            distanceText = "Distance: " + DistanceFromEvent.toString() + " km";
        }
        Label distanceLabel = new Label(distanceText);
        distanceLabel.setFont(Font.font("System", FontWeight.NORMAL, 13));
        distanceLabel.setStyle("-fx-text-fill: #757575;");

        // connections can be multiple; group identical connections and increment displayed quantity
        StringBuilder connectionsStr = new StringBuilder("Connections:\n");
        if (connections == null || connections.isEmpty()) {
            connectionsStr.append("N/A");
        } else {
            // key: connectionType|level|powerKW , value: quantity sum
            java.util.Map<String, Integer> qtySum = new java.util.LinkedHashMap<>();
            java.util.Map<String, String[]> info = new java.util.LinkedHashMap<>();

            for (ConnectionDTO connection : connections) {
                String type = connection.getConnectionType();
                String level = connection.getLevel();
                String power = String.valueOf(connection.getPowerKW());
                String qty = connection.getQuantity();

                // create key
                String keyType = (type == null ? "N/A" : type);
                String keyLevel = (level == null ? "N/A" : level);
                String keyPower = (power == null ? "N/A" : power);
                String key = keyType + "|" + keyLevel + "|" + keyPower;

                // parse quantity, default to 1 if invalid
                int qtyInt = 1;
                try {
                    if (qty != null) qtyInt = Integer.parseInt(qty);
                } catch (Exception ex) {
                    qtyInt = 1;
                }
                // accumulate
                if (!info.containsKey(key)) {
                    info.put(key, new String[]{keyType, keyLevel, keyPower});
                    qtySum.put(key, qtyInt);
                } else {
                    qtySum.put(key, qtySum.get(key) + qtyInt);
                }
            }

            // build final string
            for (java.util.Map.Entry<String, String[]> e : info.entrySet()) {
                String k = e.getKey();
                String[] parts = e.getValue();
                int totalQty = qtySum.getOrDefault(k, 1);
                connectionsStr.append(parts[0] + ", " + parts[1] + ", " + parts[2] + " kW, " + totalQty + "\n");
            }
            // remove trailing newline
            if (connectionsStr.length() > 0 && connectionsStr.charAt(connectionsStr.length() - 1) == '\n') {
                connectionsStr.setLength(connectionsStr.length() - 1);
            }
        }

        String connectionsRendered = connectionsStr.toString();
        Label connectionsLabel = new Label(connectionsRendered);
        connectionsLabel.setFont(Font.font("System", FontWeight.NORMAL, 13));
        connectionsLabel.setStyle("-fx-text-fill: #757575;");
        // Allow wrapping so long connection lists
        connectionsLabel.setWrapText(true);
        connectionsLabel.setMaxWidth(680);

    
        this.getChildren().addAll(titleLabel, addressLabel, usageCostLabel, usageTypeLabel, distanceLabel, connectionsLabel);
    }

    public ChargerDTO getCharger() {
        return charger;
    }
}
