package webg5.i18n;

import java.util.Locale;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import lombok.extern.slf4j.Slf4j;

/**
 * HelloController
 */
@Controller
@Slf4j
public class HelloController {

    @GetMapping("/")
    public String index(Locale locale) {
        log.warn("Le locale est {}", locale);
        return "index";
    }

    @GetMapping("/home")
    public String home(Locale locale) {
        log.warn("Le locale est {}", locale);
        return "home";
    }

}