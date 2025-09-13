package com.example.demo;// File: Controller.java
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

public class Controller {
  private Model model;
  private View view;
  private Timeline timeline;

  public Controller(Model model, View view) {
    this.model = model;
    this.view = view;

    setupInteractions();
    setupTimeline();
  }

  private void setupInteractions() {
    view.getFishingSlider().valueProperty().addListener((obs, oldV, newV) ->
            model.setFishingLevel(newV.intValue())
    );
    view.getPollutionSlider().valueProperty().addListener((obs, oldV, newV) ->
            model.setPollutionLevel(newV.intValue())
    );
    view.getTourismSlider().valueProperty().addListener((obs, oldV, newV) ->
            model.setTourismLevel(newV.intValue())
    );

    view.getDataButton().setOnAction(e -> view.showDataPage(model));
  }

  private void setupTimeline() {
    timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
      model.update();
      view.updatePopulations(model.getSpeciesPopulations());
      view.updateYear(model.getYearsPassed());
    }));
    timeline.setCycleCount(Timeline.INDEFINITE);
  }

  public void startSimulation() {
    timeline.play();
  }
}
