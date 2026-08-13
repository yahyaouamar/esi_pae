package webg5.scope;

import lombok.Data;

/**
 * RequestBean
 */
@Data
public class IDGenerator {

    private static int count = 0;
    private int id;

    public IDGenerator() {
        this.id = ++count;
    }    
}