package com.ecommerce;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class EcommerceApplicationTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void testGetProducts() throws Exception {
        mvc.perform(get("/api/products"))
           .andExpect(status().isOk());
    }

    @Test
    void testAddProduct() throws Exception {
        mvc.perform(post("/api/products")
            .contentType("application/json")
            .content("""
                {
                    "name": "Laptop",
                    "category": "Electronics",
                    "price": 45000,
                    "quantity": 10
                }
                """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.name").value("Laptop"));
    }
}
