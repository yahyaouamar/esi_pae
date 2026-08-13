package webg5.js.bmi;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * BMIResponse
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BMIResponse {
    private double bmi;
    private String corpulence;
}