package com.kalya.arborealarchive_backend.entity;

import javax.persistence.*;

@Entity
@Table(name = "growth_conditions")
public class GrowthConditionsEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long growthConditionId;
    
    @OneToOne
    @JoinColumn(name = "tree_id")
    private TreeEntity tree;
    
    private String sunlight;
    private String soilType;
    private Integer minTemperature;
    private Integer maxTemperature;
    private Integer minPrecipitation;
    private Integer maxPrecipitation;
    
    // Constructors, getters, setters
    public GrowthConditionsEntity() {}
    
    public Long getGrowthConditionId() { return growthConditionId; }
    public void setGrowthConditionId(Long growthConditionId) { this.growthConditionId = growthConditionId; }
    
    public TreeEntity getTree() { return tree; }
    public void setTree(TreeEntity tree) { this.tree = tree; }
    
    public String getSunlight() { return sunlight; }
    public void setSunlight(String sunlight) { this.sunlight = sunlight; }
    
    public String getSoilType() { return soilType; }
    public void setSoilType(String soilType) { this.soilType = soilType; }
    
    public Integer getMinTemperature() { return minTemperature; }
    public void setMinTemperature(Integer minTemperature) { this.minTemperature = minTemperature; }
    
    public Integer getMaxTemperature() { return maxTemperature; }
    public void setMaxTemperature(Integer maxTemperature) { this.maxTemperature = maxTemperature; }
    
    public Integer getMinPrecipitation() { return minPrecipitation; }
    public void setMinPrecipitation(Integer minPrecipitation) { this.minPrecipitation = minPrecipitation; }
    
    public Integer getMaxPrecipitation() { return maxPrecipitation; }
    public void setMaxPrecipitation(Integer maxPrecipitation) { this.maxPrecipitation = maxPrecipitation; }
}
