package webg5.rest.tuto;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * HelloRest
 */
@RestController
@CrossOrigin(origins="*")
@RequestMapping("/api")
public class HelloRest {
    @GetMapping("/hello")
    public String hello() {
        return "Hello, world !";
    }
}