package com.example.demo;// File: View.java
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class View {
  private Stage stage;
  private Model model;
  private Map<String, Label> populationLabels = new HashMap<>();
  private Slider fishingSlider = new Slider(0, 10, 0);
  private Slider pollutionSlider = new Slider(0, 10, 0);
  private Slider tourismSlider = new Slider(0, 10, 0);
  private Button dataButton = new Button("📊 Data");
  private Label yearLabel = new Label("Year: 0");

  public View(Stage stage, Model model) {
    this.stage = stage;
    this.model = model;
    setupUI();
  }

  private void setupUI() {
    VBox root = new VBox(20);
    root.setPadding(new Insets(15));

    Label title = new Label("Antarctic Biosphere Simulation");
    title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

    // Species grid with icons
    GridPane speciesGrid = new GridPane();
    speciesGrid.setVgap(10);
    speciesGrid.setHgap(20);

    int row = 0;
    for (String species : model.getSpeciesPopulations().keySet()) {
      HBox speciesBox = new HBox(10);

      // Load species icon (PNG in resources folder, fallback if missing)
      ImageView icon;
      try {
        Image image = new Image(getClass().getResourceAsStream("/icons/" + species.toLowerCase() + ".png"), 32, 32, true, true);
        icon = new ImageView(image);
      } catch (Exception e) {
        icon = new ImageView(); // empty if no icon found
      }

      Label label = new Label(species + ": " + model.getSpeciesPopulations().get(species));
      populationLabels.put(species, label);

      speciesBox.getChildren().addAll(icon, label);
      speciesGrid.add(speciesBox, 0, row++);
    }

    // Human impacts section
    Label impactsTitle = new Label("Human Impacts");
    impactsTitle.setStyle("-fx-font-size: 16px; -fx-underline: true;");

    VBox impactsBox = new VBox(15);

    // Fishing row
    HBox fishingBox = new HBox(10, new Label("Fishing"), fishingSlider);
    Tooltip.install(fishingSlider, new Tooltip("Fishing activity level"));

    // Pollution row
    HBox pollutionBox = new HBox(10, new Label("Pollution"), pollutionSlider);
    Tooltip.install(pollutionSlider, new Tooltip("Plastic pollution level"));

    // Tourism row
    HBox tourismBox = new HBox(10, new Label("Tourism"), tourismSlider);
    Tooltip.install(tourismSlider, new Tooltip("Tourism disturbance level"));

    impactsBox.getChildren().addAll(fishingBox, pollutionBox, tourismBox, dataButton);

    root.getChildren().addAll(title, yearLabel, speciesGrid, impactsTitle, impactsBox);
    stage.setScene(new Scene(root, 650, 500));
  }

  public void updatePopulations(Map<String, Integer> populations) {
    for (String species : populations.keySet()) {
      populationLabels.get(species).setText(species + ": " + populations.get(species));
    }
  }

  public void updateYear(int year) {
    yearLabel.setText("Year: " + year);
  }

  public void show() {
    stage.setTitle("Antarctic Biosphere Simulation");
    stage.show();
  }

  public Slider getFishingSlider() { return fishingSlider; }
  public Slider getPollutionSlider() { return pollutionSlider; }
  public Slider getTourismSlider() { return tourismSlider; }
  public Button getDataButton() { return dataButton; }

  public void showDataPage(Model model) {
    Stage dataStage = new Stage();
    dataStage.setTitle("Data Analysis");

    NumberAxis xAxis = new NumberAxis();
    xAxis.setLabel("Year");
    NumberAxis yAxis = new NumberAxis();
    yAxis.setLabel("Biodiversity Score");

    LineChart<Number, Number> chart = new LineChart<>(xAxis, yAxis);
    chart.setTitle("Biodiversity Over Time");

    XYChart.Series<Number, Number> series = new XYChart.Series<>();
    series.setName("Biodiversity Score");

    List<Integer> history = model.getBiodiversityHistory();
    for (int year = 0; year < history.size(); year++) {
      series.getData().add(new XYChart.Data<>(year, history.get(year)));
    }

    chart.getData().add(series);
    VBox root = new VBox(chart);
    root.setPadding(new Insets(10));
    dataStage.setScene(new Scene(root, 500, 400));
    dataStage.show();
  }
}
