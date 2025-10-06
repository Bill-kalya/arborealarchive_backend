@RestController
@RequestMapping("/api/trees")
@CrossOrigin(origins = "*") // Configure for production
public class TreeController {
    
    @Autowired
    private TreeService treeService;
    
    @GetMapping
    public ResponseEntity<List<TreeSummaryDTO>> getTrees(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search) {
        
        List<TreeSummaryDTO> trees = treeService.getTrees(category, search);
        return ResponseEntity.ok(trees);
    }
    
    @GetMapping("/{treeId}")
    public ResponseEntity<TreeResponseDTO> getTreeById(@PathVariable Long treeId) {
        TreeResponseDTO tree = treeService.getTreeById(treeId);
        return ResponseEntity.ok(tree);
    }
    
    @GetMapping("/categories")
    public ResponseEntity<List<String>> getCategories() {
        List<String> categories = treeService.getAllCategories();
        return ResponseEntity.ok(categories);
    }
}