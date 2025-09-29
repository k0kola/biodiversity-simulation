# Antarctic Biosphere Simulation

## Overview

An **interactive JavaFX simulation** of an Antarctic island ecosystem, showing how human activities such as fishing, plastic pollution, and tourism affect species populations (penguins, seals, fishes, birds, shrimps). Designed with **MVC architecture** and featuring real-time updates, icons, and a data visualization page.

## Features

* Species population visualization with dynamic updates.
* Human activity controls (sliders for fishing, pollution, tourism).
* Timeline with year counter to simulate ecosystem evolution.
* Data analysis view: charts of biodiversity trends over time.
* Extensible for integrating real datasets from **PANGAEA** and **CCAMLR**.

## Skills Demonstrated

* Java, JavaFX (GUI design)
* MVC software architecture
* Simulation and data visualization

## How to Run

1. Install Java 11+ and JavaFX.
2. Compile and run with JavaFX on your module path:

   ```bash
   javac --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.fxml *.java
   java --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.fxml Main
   ```

