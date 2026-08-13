package webg5.rest.tuto;

import java.util.Date;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * HelloRest
 */
@RestController
@RequestMapping(path = "/api/helloup/{name}")
public class HelloRestUrlParam {
    @GetMapping
    public String hello(@PathVariable("name") String name) {
        return "Hello, " + name + " !";
    }
}