package com.example.bst.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BstService {
    private final ObjectMapper mapper = new ObjectMapper();

    public List<Integer> parseNumbers(String raw){
        if (raw == null || raw.isBlank())
            throw new IllegalArgumentException("numbers cannot be empty");
        String[] parts = raw.split("[,\\s]+");
        List<Integer> out = new ArrayList<>();
        for (String p : parts) {
            if (p.isBlank()) continue;
            try {
                out.add(Integer.parseInt(p.trim()));
            } catch (NumberFormatException nfe) {
                throw new IllegalArgumentException("Invalid number: '" + p + "'");
            }
        }
        if (out.isEmpty())
            throw new IllegalArgumentException("No valid numbers were provided");
        return out;
    }

    public TreeNode build(List<Integer> nums) {
        TreeNode root = null;
        for (Integer n : nums) if (n != null) root = insert(root, n);
        return root;
    }

    private TreeNode insert(TreeNode node, int v) {
        if (node == null) return new TreeNode(v);
        if (v < node.value) node.left = insert(node.left, v);
        else node.right = insert(node.right, v);
        return node;
    }

    public String toJson(TreeNode root) {
        try { return mapper.writeValueAsString(root); }
        catch (Exception e) { throw new RuntimeException(e); }
    }

    
}
