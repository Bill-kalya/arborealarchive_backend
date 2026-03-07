package com.kalya.arborealarchive_backend.dto;

public class TreeSummaryDTO {
    private Long id;
    private String commonName;
    private String scientificName;
    private String imageUrl;

    public TreeSummaryDTO() {}

    public TreeSummaryDTO(Long id, String commonName, String scientificName, String imageUrl) {
        this.id = id;
        this.commonName = commonName;
        this.scientificName = scientificName;
        this.imageUrl = imageUrl;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCommonName() { return commonName; }
    public void setCommonName(String commonName) { this.commonName = commonName; }
    public String getScientificName() { return scientificName; }
    public void setScientificName(String scientificName) { this.scientificName = scientificName; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
