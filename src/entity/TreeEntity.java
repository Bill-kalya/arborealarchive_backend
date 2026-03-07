package com.kalya.arborealarchive_backend.entity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "trees")
public class TreeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long treeId;
    
    private String commonName;
    private String scientificName;
    private String family;
    private Integer lifespanMin;
    private Integer lifespanMax;
    private Integer growthTimeMaturity;
    private String description;
    private String imageUrl;
    private Boolean isEdible;
    
    @ManyToMany
    @JoinTable(
        name = "tree_categories",
        joinColumns = @JoinColumn(name = "tree_id"),
        inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<CategoryEntity> categories = new HashSet<>();
    
    @OneToOne(mappedBy = "tree", cascade = CascadeType.ALL)
    private GrowthConditionsEntity growthConditions;
    
    @OneToMany(mappedBy = "tree", cascade = CascadeType.ALL)
    private List<DistributionEntity> distribution = new ArrayList<>();
    
    @OneToMany(mappedBy = "tree", cascade = CascadeType.ALL)
    private List<TreeFactEntity> facts = new ArrayList<>();
    
    @OneToOne(mappedBy = "tree", cascade = CascadeType.ALL)
    private FoodDetailsEntity foodDetails;
    
    // Constructors, getters, setters
}
