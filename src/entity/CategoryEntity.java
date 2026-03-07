package com.kalya.arborealarchive_backend.entity;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "categories")
public class CategoryEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long categoryId;
    
    private String categoryName;
    
    @ManyToMany(mappedBy = "categories")
    private Set<TreeEntity> trees = new HashSet<>();
    
    // Constructors, getters, setters
    public CategoryEntity() {}
    
    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
    
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    
    public Set<TreeEntity> getTrees() { return trees; }
    public void setTrees(Set<TreeEntity> trees) { this.trees = trees; }
}
