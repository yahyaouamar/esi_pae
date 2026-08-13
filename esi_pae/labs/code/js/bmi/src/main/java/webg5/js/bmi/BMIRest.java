package webg5.js.bmi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * BMIRest
 */
@RestController
@RequestMapping("/api/bmi")
public class BMIRest {

    @Autowired
    private BMIService bmiService;

    @GetMapping
    public BMIResponse bmi( 
                    @RequestParam int height,
                    @RequestParam int weight,
                    @RequestParam String gender) {
        double bmi = bmiService.computeBMI(height, weight);
        String corpulence = bmiService.computeCategory(bmi, gender);
        return new BMIResponse(bmi,corpulence);
    }
}
