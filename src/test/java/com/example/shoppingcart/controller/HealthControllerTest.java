package com.example.shoppingcart.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.mongodb.core.MongoTemplate;
import com.example.shoppingcart.repository.ProductRepository;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HealthController.class)
@AutoConfigureMockMvc(addFilters = false)
class HealthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MongoTemplate mongoTemplate;

    @MockBean
    private ProductRepository productRepository;

    @Test
    void health_returnsUpWhenMongoPingSucceeds() throws Exception {
        when(mongoTemplate.executeCommand("{ ping: 1 }")).thenReturn(null);

        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.module").value("shopping-cart"))
                .andExpect(jsonPath("$.endpoint").value("health"))
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.mongo").value("UP"));
    }

    @Test
    void health_returnsDownWhenMongoPingFails() throws Exception {
        doThrow(new RuntimeException("Mongo unreachable"))
                .when(mongoTemplate).executeCommand("{ ping: 1 }");

        mockMvc.perform(get("/api/health"))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.endpoint").value("health"))
                .andExpect(jsonPath("$.status").value("DOWN"))
                .andExpect(jsonPath("$.mongo").value("DOWN"));
    }

    @Test
    void liveness_returnsUpWithoutMongoCheck() throws Exception {
        mockMvc.perform(get("/api/health/live"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.module").value("shopping-cart"))
                .andExpect(jsonPath("$.endpoint").value("liveness"))
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void readiness_returnsUpWhenMongoPingSucceeds() throws Exception {
        when(mongoTemplate.executeCommand("{ ping: 1 }")).thenReturn(null);

        mockMvc.perform(get("/api/health/ready"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.module").value("shopping-cart"))
                .andExpect(jsonPath("$.endpoint").value("readiness"))
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.mongo").value("UP"));
    }

    @Test
    void readiness_returnsDownWhenMongoPingFails() throws Exception {
        doThrow(new RuntimeException("Mongo unreachable"))
                .when(mongoTemplate).executeCommand("{ ping: 1 }");

        mockMvc.perform(get("/api/health/ready"))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.endpoint").value("readiness"))
                .andExpect(jsonPath("$.status").value("DOWN"))
                .andExpect(jsonPath("$.mongo").value("DOWN"));
    }
}
