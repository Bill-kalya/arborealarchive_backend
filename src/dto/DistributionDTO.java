package com.kalya.arborealarchive_backend.dto;

public class DistributionDTO {
    private String region;
    
    public DistributionDTO() {}
    
    public DistributionDTO(String region) {
        this.region = region;
    }
    
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
}
