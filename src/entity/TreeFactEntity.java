package com.kalya.arborealarchive_backend.entity;

import javax.persistence.*;

@Entity
@Table(name = "tree_facts")
public class TreeFactEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long factId;
    
    @ManyToOne
    @JoinColumn(name = "tree_id")
    private TreeEntity tree;
    
    private String fact;
    
    // Constructors, getters, setters
    public TreeFactEntity() {}
    
    public Long getFactId() { return factId; }
    public void setFactId(Long factId) { this.factId = factId; }
    
    public TreeEntity getTree() { return tree; }
    public void setTree(TreeEntity tree) { this.tree = tree; }
    
    public String getFact() { return fact; }
    public void setFact(String fact) { this.fact = fact; }
}
