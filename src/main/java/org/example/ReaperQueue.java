package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Getter
@Setter
public class ReaperQueue {
    private List<Cell> reaperQueue;

    public ReaperQueue(Cell cell) {
        reaperQueue = new ArrayList<>();
        reaperQueue.add(cell);
    }

    public void addCell(Cell cell) {
        reaperQueue.add(0, cell);
    }

    public Cell removeTopOfQueue() {
        return reaperQueue.removeLast();
    }

    public void reorderQueue() {
        reaperQueue.sort(Comparator.comparingInt(c -> c.getCpu().getErrorNum()));
    }
}
