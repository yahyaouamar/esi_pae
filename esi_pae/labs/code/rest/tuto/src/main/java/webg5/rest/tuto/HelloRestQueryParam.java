package webg5.rest.tuto;

import java.util.Date;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * HelloRest
 */
@RestController
@CrossOrigin(origins="*")
@RequestMapping(path = "/api/helloqp")
public class HelloRestQueryParam {
    @GetMapping
    public String hello(@RequestParam(defaultValue = "Inconnu") String name) {
        return "Hello, " + name + " !";
    }
}