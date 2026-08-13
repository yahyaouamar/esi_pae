package be.esi.internationalisation;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@ControllerAdvice
public class LocalService {
    @ModelAttribute
    public LocalService localService() {
        return new LocalService();
    }

    public String changeTo(String lang) {
        return ServletUriComponentsBuilder
                .fromCurrentRequest()
                .replaceQueryParam("lang", lang)
                .toUriString();
    }
}