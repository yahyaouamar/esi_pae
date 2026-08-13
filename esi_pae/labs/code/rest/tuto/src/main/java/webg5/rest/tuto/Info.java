package webg5.rest.tuto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Info
 */
@Data
@AllArgsConstructor
public class Info {
    private String message;
    private Date date;
}