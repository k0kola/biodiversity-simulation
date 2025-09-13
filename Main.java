package com.example.demo;// File: Main.java
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
  @Override
  public void start(Stage primaryStage) {
    Model model = new Model();
    View view = new View(primaryStage, model);
    Controller controller = new Controller(model, view);
    view.show();
    controller.startSimulation();
  }

  public static void main(String[] args) {
    launch(args);
  }
}
