package com.eventpower;

import com.eventpower.EventApplication.StageReadyEvent;
import com.eventpower.view.MainView;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Component
public class StageInitializer implements ApplicationListener<StageReadyEvent> {
    private final String applicationTitle;
    private final MainView mainView;

    public StageInitializer(@Value("${spring.application.ui.title}") String applicationTitle,
                            MainView mainView) {
        this.applicationTitle = applicationTitle;
        this.mainView = mainView;
    }

    @Override
    public void onApplicationEvent(StageReadyEvent event) {
        Stage stage = event.getStage();
        Scene scene = new Scene(mainView.getView(), 800, 600);
        stage.setScene(scene);
        stage.setTitle(applicationTitle);
        stage.show();
    }
}