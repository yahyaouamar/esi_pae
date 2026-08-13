package com.example.demo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc; // Permet de simuler le navigateur
import org.springframework.boot.test.context.SpringBootTest; // Permet de simuler le navigateur
import org.springframework.test.web.servlet.MockMvc; // Permet de simuler le navigateur

@SpringBootTest
@AutoConfigureMockMvc
public class WelcomeControllerTest {

@Autowired
private MockMvc mockMvc; // Permet de simuler le navigateur

@Test
public void testWelcomePage() throws Exception {
mockMvc.perform( get("/welcome?name=mcd")).andExpect(status().isOk()).andExpect(view().name("welcome")).andExpect(content().string(Matchers.containsString("mcd"))
);
}
}