package com.kalya.arborealarchive_backend.dto;

public class GrowthConditionsDTO {
    private String sunlight;
    private String soilType;
    private Integer minTemperature;
    private Integer maxTemperature;
    private Integer minPrecipitation;
    private Integer maxPrecipitation;
    
    public GrowthConditionsDTO() {}
    
    public GrowthConditionsDTO(String sunlight, String soilType, Integer minTemperature, 
                               Integer maxTemperature, Integer minPrecipitation, Integer maxPrecipitation) {
        this.sunlight = sunlight;
        this.soilType = soilType;
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
        this.minPrecipitation = minPrecipitation;
        this.maxPrecipitation = maxPrecipitation;
    }
    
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
