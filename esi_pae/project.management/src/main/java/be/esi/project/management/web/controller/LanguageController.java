package be.esi.project.management.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Locale;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class LanguageController {

    @GetMapping("/change-lang")
    public String changeLang(@RequestParam String lang, HttpServletRequest request) {
        // Set the new locale based on the selected language
        Locale newLocale = new Locale(lang);
        request.getSession().setAttribute("org.springframework.web.servlet.i18n.SessionLocaleResolver.LOCALE", newLocale);

        // Redirect back to the current page or the home page
        String referer = request.getHeader("Referer");
        return "redirect:" + (referer != null ? referer : "/");
    }
}