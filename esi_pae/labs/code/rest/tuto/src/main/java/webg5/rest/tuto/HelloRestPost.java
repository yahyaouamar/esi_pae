package webg5.rest.tuto;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * HelloRest
 */
@RestController
@CrossOrigin(origins="*")
@RequestMapping(path = "/api/hellopost")
public class HelloRestPost {
    @PostMapping
    public String hello(String name) {
        return "Hello, " + name + " !";
    }
}