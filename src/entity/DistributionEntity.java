package com.kalya.arborealarchive_backend.entity;

import javax.persistence.*;

@Entity
@Table(name = "distributions")
public class DistributionEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long distributionId;
    
    @ManyToOne
    @JoinColumn(name = "tree_id")
    private TreeEntity tree;
    
    private String region;
    
    // Constructors, getters, setters
    public DistributionEntity() {}
    
    public Long getDistributionId() { return distributionId; }
    public void setDistributionId(Long distributionId) { this.distributionId = distributionId; }
    
    public TreeEntity getTree() { return tree; }
    public void setTree(TreeEntity tree) { this.tree = tree; }
    
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
}
