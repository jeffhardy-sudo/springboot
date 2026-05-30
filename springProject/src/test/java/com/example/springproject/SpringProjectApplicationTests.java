package com.example.springproject;

import com.cn.SpringBootRun;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.lessThanOrEqualTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = SpringBootRun.class)
@AutoConfigureMockMvc
class SpringProjectApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }

    @Test
    void rollDiceReturnsRequestedDice() throws Exception {
        mockMvc.perform(get("/api/dice/roll")
                        .param("count", "3")
                        .param("sides", "6"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(3))
                .andExpect(jsonPath("$.sides").value(6))
                .andExpect(jsonPath("$.rolls", hasSize(3)))
                .andExpect(jsonPath("$.rolls[*]", everyItem(greaterThanOrEqualTo(1))))
                .andExpect(jsonPath("$.rolls[*]", everyItem(lessThanOrEqualTo(6))))
                .andExpect(jsonPath("$.total").isNumber())
                .andExpect(jsonPath("$.rolledAt").isString());
    }

    @Test
    void rollDiceRejectsInvalidCount() throws Exception {
        mockMvc.perform(get("/api/dice/roll")
                        .param("count", "0")
                        .param("sides", "6"))
                .andExpect(status().isBadRequest());
    }
}
