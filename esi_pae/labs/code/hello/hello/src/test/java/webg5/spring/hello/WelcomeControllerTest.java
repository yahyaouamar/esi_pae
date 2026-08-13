package webg5.spring.hello;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.hamcrest.Matchers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class WelcomeControllerTest {

    @Autowired 
    private MockMvc mockMvc;    // Permet de simuler le navigateur

    @Test
    public void testWelcomePage() throws Exception {
        mockMvc.perform( get("/welcome?name=mcd"))   // L'url à tester
            .andExpect(status().isOk())         // La page est retournée
            .andExpect(view().name("welcome"))  // Générée à partir du template welcome
                                                // Elle contient le texte attendu
            .andExpect(content().string(Matchers.containsString("mcd"))
        );
    }
}