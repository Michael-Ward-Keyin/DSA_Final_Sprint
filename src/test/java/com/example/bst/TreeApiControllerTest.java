package com.example.bst;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TreeApiControllerTest {

    @Autowired MockMvc mvc;

    @Test
    void createTree_returnsJson() throws Exception {
        mvc.perform(post("/api/trees")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"numbers\":\"7,3,9,1,5\"}"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$.tree.value").value(7))
           .andExpect(jsonPath("$.tree.left.value").value(3))
           .andExpect(jsonPath("$.tree.right.value").value(9));
    }

    @Test
    void createTree_badInput_returns400() throws Exception {
        mvc.perform(post("/api/trees")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"numbers\":\"7, x\"}"))
           .andExpect(status().isBadRequest())
           .andExpect(jsonPath("$.error").value("Bad Request"));
    }
}
