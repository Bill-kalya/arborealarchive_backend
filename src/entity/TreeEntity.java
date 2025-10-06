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
    
    // Constructors, getters, setters
}