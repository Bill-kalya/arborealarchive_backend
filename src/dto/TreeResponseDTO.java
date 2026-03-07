package com.kalya.arborealarchive_backend.dto;

import java.util.List;

public class TreeResponseDTO {
    private Long id;
    private String commonName;
    private String scientificName;
    private String family;
    private String imageUrl;
    private String description;
    private List<String> distributions;

    public TreeResponseDTO() {}

    public TreeResponseDTO(Long id, String commonName, String scientificName, String family, String imageUrl, String description, List<String> distributions) {
        this.id = id;
        this.commonName = commonName;
        this.scientificName = scientificName;
        this.family = family;
        this.imageUrl = imageUrl;
        this.description = description;
        this.distributions = distributions;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCommonName() { return commonName; }
    public void setCommonName(String commonName) { this.commonName = commonName; }
    public String getScientificName() { return scientificName; }
    public void setScientificName(String scientificName) { this.scientificName = scientificName; }
    public String getFamily() { return family; }
    public void setFamily(String family) { this.family = family; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public List<String> getDistributions() { return distributions; }
    public void setDistributions(List<String> distributions) { this.distributions = distributions; }
}
