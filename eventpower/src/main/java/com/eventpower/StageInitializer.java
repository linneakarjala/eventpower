package com.eventpower;

import com.eventpower.EventApplication.StageReadyEvent;
import com.eventpower.controller.Presenter;
import com.eventpower.view.ChargerView;
import com.eventpower.view.EventView;
import com.eventpower.view.MainView;
import javafx.application.HostServices;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Component
public class StageInitializer implements ApplicationListener<StageReadyEvent> {
    private final String applicationTitle;
    private final MainView mainView;
    private final EventView eventView;
    private final ChargerView chargerView;

    public StageInitializer(@Value("${spring.application.ui.title}") String applicationTitle,
                            MainView mainView, EventView eventView, ChargerView chargerView) {
        this.applicationTitle = applicationTitle;
        this.mainView = mainView;
        this.eventView = eventView;
        this.chargerView = chargerView;
    }

    @Override
    public void onApplicationEvent(StageReadyEvent event) {
        Stage stage = event.getStage();
        stage.setTitle(applicationTitle);

        HostServices hostServices = event.getHostServices();

        Presenter presenter = new Presenter(stage, mainView, eventView, chargerView, hostServices);
        presenter.initialize();

        stage.show();
    }
}