package mcd.lombok;

import lombok.Value;

@Value
public class Position {
    private final int row;
    private final int column;
}
