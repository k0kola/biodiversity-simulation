package com.example.demo;// File: Model.java
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class Model {
  private Map<String, Integer> speciesPopulations = new HashMap<>();
  private int fishingLevel = 0;
  private int pollutionLevel = 0;
  private int tourismLevel = 0;
  private int yearsPassed = 0;
  private List<Integer> biodiversityHistory = new ArrayList<>();

  public Model() {
    speciesPopulations.put("Penguins", 1000);
    speciesPopulations.put("Seals", 500);
    speciesPopulations.put("Fishes", 5000);
    speciesPopulations.put("Birds", 800);
    speciesPopulations.put("Shrimps", 3000);
  }

  public Map<String, Integer> getSpeciesPopulations() {
    return speciesPopulations;
  }

  public void setFishingLevel(int level) { fishingLevel = level; }
  public void setPollutionLevel(int level) { pollutionLevel = level; }
  public void setTourismLevel(int level) { tourismLevel = level; }

  public int getFishingLevel() { return fishingLevel; }
  public int getPollutionLevel() { return pollutionLevel; }
  public int getTourismLevel() { return tourismLevel; }
  public int getYearsPassed() { return yearsPassed; }

  public void update() {
    yearsPassed++;

    // Apply fishing effect
    int fishes = speciesPopulations.get("Fishes") - fishingLevel * 5;
    fishes = Math.max(fishes, 0);
    speciesPopulations.put("Fishes", fishes);

    // Apply pollution effect
    for (String species : speciesPopulations.keySet()) {
      int pop = speciesPopulations.get(species);
      pop -= pollutionLevel;
      pop = Math.max(pop, 0);
      speciesPopulations.put(species, pop);
    }

    // Apply tourism effect (disturbs seals/birds)
    int seals = speciesPopulations.get("Seals") - tourismLevel * 2;
    int birds = speciesPopulations.get("Birds") - tourismLevel * 2;
    speciesPopulations.put("Seals", Math.max(seals, 0));
    speciesPopulations.put("Birds", Math.max(birds, 0));

    biodiversityHistory.add(getBiodiversityScore());
  }

  // Example biodiversity score: sum of populations
  public int getBiodiversityScore() {
    return speciesPopulations.values().stream().mapToInt(Integer::intValue).sum();
  }

  public List<Integer> getBiodiversityHistory() { return biodiversityHistory; }
}
