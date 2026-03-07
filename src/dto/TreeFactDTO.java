package com.kalya.arborealarchive_backend.dto;

public class TreeFactDTO {
    private String fact;
    
    public TreeFactDTO() {}
    
    public TreeFactDTO(String fact) {
        this.fact = fact;
    }
    
    public String getFact() { return fact; }
    public void setFact(String fact) { this.fact = fact; }
}
