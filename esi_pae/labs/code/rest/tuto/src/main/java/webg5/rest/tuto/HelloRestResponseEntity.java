package webg5.rest.tuto;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
@RequestMapping(path = "/api/hellore")
public class HelloRestResponseEntity {
    @GetMapping
    public ResponseEntity<String> hello(@RequestParam String name) {
        if ("mcd".equals(name)) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>("Hello, " + name + " !", HttpStatus.OK);
        }
    }
}