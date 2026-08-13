package webg5.spring.hello;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * HomeController
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String welcome() {
        return "welcome";
    } 

    @GetMapping("/home")
    public String home() {
        return "home";
    }
 
}