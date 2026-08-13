package webg5.securite;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * SecurityCtrl
 */
@Controller
public class SecurityCtrl {
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}