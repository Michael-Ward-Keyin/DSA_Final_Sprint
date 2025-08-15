package com.example.bst.controller;

import com.example.bst.model.TreeRecord;
import com.example.bst.repo.TreeRecordRepository;
import com.example.bst.service.BstService;
import com.example.bst.service.TreeNode;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TreeApiController {
    private final BstService bst;
    private final TreeRecordRepository repo;

    public TreeApiController(BstService bst, TreeRecordRepository repo) {
        this.bst = bst; this.repo = repo;
    }

    // POST /api/trees  body: { "numbers": "7,3,9,1,5" }
    @PostMapping("/trees")
    public Map<String,Object> createTree(@RequestBody Map<String,String> payload) {
        String raw = payload.getOrDefault("numbers", "");
        var nums = bst.parseNumbers(raw);
        TreeNode root = bst.build(nums);
        String json = bst.toJson(root);
        var saved = repo.save(new TreeRecord(raw.trim(), json));
        return Map.of(
            "id", saved.getId(),
            "inputNumbers", saved.getInputNumbers(),
            "tree", root,
            "createdAt", saved.getCreatedAt()
        );
    }

    // GET /api/trees
    @GetMapping("/trees")
    public List<TreeRecord> listTrees() {
        return repo.findAll().stream()
            .sorted(Comparator.comparing(TreeRecord::getCreatedAt).reversed())
            .toList();
    }

    // GET /api/trees/{id}
    @GetMapping("/trees/{id}")
    public TreeRecord getOne(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }
}
