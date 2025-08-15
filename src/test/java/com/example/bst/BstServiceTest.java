package com.example.bst;

import com.example.bst.service.BstService;
import com.example.bst.service.TreeNode;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BstServiceTest {

    @Test
    void buildsBst() {
        var svc = new BstService();
        TreeNode r = svc.build(List.of(7,3,9,1,5));
        assertEquals(7, r.value);
        assertEquals(3, r.left.value);
        assertEquals(9, r.right.value);
        assertEquals(1, r.left.left.value);
        assertEquals(5, r.left.right.value);
    }

    @Test
    void parseNumbers_okCommaSpace() {
        var svc = new BstService();
        assertEquals(List.of(7,3,9,1,5), svc.parseNumbers("7, 3  9 ,1,5"));
    }

    @Test
    void parseNumbers_invalidThrows400() {
        var svc = new BstService();
        var ex = assertThrows(IllegalArgumentException.class,
                () -> svc.parseNumbers("7, x"));
        assertTrue(ex.getMessage().contains("Invalid number"));
    }
}
