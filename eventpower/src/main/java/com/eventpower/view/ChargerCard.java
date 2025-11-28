package com.eventpower.view;

import com.eventpower.dto.ChargerDTO;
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

        String Title = charger.getTitle();
        String Address  = charger.getAddress();
        String UsageCost = charger.getUsageCost();
        String UsageType = charger.getUsageType();
        Float DistanceFromEvent = charger.getDistanceFromEvent();

        Label titleLabel = new Label(Title);
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 15));
        titleLabel.setStyle("-fx-text-fill: #212121;");
        titleLabel.setWrapText(true);
        titleLabel.setMaxWidth(250);

        Label addressLabel = new Label(Address);
        addressLabel.setFont(Font.font("System", FontWeight.NORMAL, 13));
        addressLabel.setStyle("-fx-text-fill: #757575;");

        Label usageCostLabel = new Label(UsageCost);
        usageCostLabel.setFont(Font.font("System", FontWeight.NORMAL, 13));
        usageCostLabel.setStyle("-fx-text-fill: #757575;");

        Label usageTypeLabel = new Label(UsageType);
        usageTypeLabel.setFont(Font.font("System", FontWeight.NORMAL, 13));
        usageTypeLabel.setStyle("-fx-text-fill: #757575;");

        Label distanceLabel = new Label(DistanceFromEvent.toString() + " km");
        distanceLabel.setFont(Font.font("System", FontWeight.NORMAL, 13));
        distanceLabel.setStyle("-fx-text-fill: #757575;");



        this.getChildren().addAll(titleLabel, addressLabel, usageCostLabel, usageTypeLabel, distanceLabel);
    }

    public ChargerDTO getCharger() {
        return charger;
    }
}
