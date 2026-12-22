package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

import static org.example.Main.RAND;

@Getter
@Setter
public class GenomeOccurrenceValue {
    private List<Cell> cellList;
    private int r;
    private int g;
    private int b;
    private boolean extinct;

    public GenomeOccurrenceValue() {
        cellList = new ArrayList<>();
        r = RAND.nextInt(255);
        g = RAND.nextInt(255);
        b = RAND.nextInt(255);
        extinct = false;
    }
}
