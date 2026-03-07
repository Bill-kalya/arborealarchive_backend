package com.kalya.arborealarchive_backend.entity;

import javax.persistence.*;

@Entity
@Table(name = "food_details")
public class FoodDetailsEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long foodDetailsId;
    
    @OneToOne
    @JoinColumn(name = "tree_id")
    private TreeEntity tree;
    
    private String foodType; // fruit, nut, leaf, sap, bark, seed, flower
    private String edibleParts;
    private String harvestSeason;
    private String nutritionalInfo;
    private String preparationNotes;
    
    // Constructors, getters, setters
    public FoodDetailsEntity() {}
    
    public Long getFoodDetailsId() { return foodDetailsId; }
    public void setFoodDetailsId(Long foodDetailsId) { this.foodDetailsId = foodDetailsId; }
    
    public TreeEntity getTree() { return tree; }
    public void setTree(TreeEntity tree) { this.tree = tree; }
    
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

