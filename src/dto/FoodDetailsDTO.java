package com.kalya.arborealarchive_backend.dto;

public class FoodDetailsDTO {
    private String foodType;
    private String edibleParts;
    private String harvestSeason;
    private String nutritionalInfo;
    private String preparationNotes;
    
    public FoodDetailsDTO() {}
    
    public FoodDetailsDTO(String foodType, String edibleParts, String harvestSeason, 
                          String nutritionalInfo, String preparationNotes) {
        this.foodType = foodType;
        this.edibleParts = edibleParts;
        this.harvestSeason = harvestSeason;
        this.nutritionalInfo = nutritionalInfo;
        this.preparationNotes = preparationNotes;
    }
    
    public String getFoodType() { return foodType; }
    public void setFoodType(String foodType) { this.foodType = foodType; }
    
    public String getEdibleParts() { return edibleParts; }
    public void setEdibleParts(String edibleParts) { this.edibleParts = edibleParts; }
    
    public String getHarvestSeason() { return harvestSeason; }
    public void setHarvestSeason(String harvestSeason) { this.harvestSeason = harvestSeason; }
    
    public String getNutritionalInfo() { return nutritionalInfo; }
    public void setNutritionalInfo(String nutritionalInfo) { this.nutritionalInfo = nutritionalInfo; }
    
    public String getPreparationNotes() { return preparationNotes; }
    public void setPreparationNotes(String preparationNotes) { this.preparationNotes = preparationNotes; }
}

