package be.esi.pae.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PaeController {
    @GetMapping("/")
    public String home() {
        return "accueil";
    }
    @GetMapping("/index_vue")
    public String index_vue() {
        return "mono_page/index_vue";
    }
}