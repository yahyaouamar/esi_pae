package test.java.webg5.vscode;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class WelcomeControllerTest {

    @Autowired
    private MockMvc mockMvc; // Permet de simuler le navigateur

    @Test
    public void testWelcomePage() throws Exception {
        mockMvc.perform(get("/welcome?name=mcd")) // L’url à tester
                .andExpect(status().isOk()) // La page est retournée
                .andExpect(view().name("welcome")) // Générée à partir du template welcome
                // Elle contient le texte attendu
                .andExpect(content().string(Matchers.containsString("mcd")));
    }
}