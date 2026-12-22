package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class TimeSlicer {
    private static final double SLICER_POWER = 1;
    private List<Cell> slicerQueue;
    private Cell runningCell;
    private int instructionsLeftInSlice;

    public TimeSlicer(Cell cell) {
        slicerQueue = new ArrayList<>();
        slicerQueue.add(cell);
        runningCell = cell;
        instructionsLeftInSlice = getTimeSliceForCell(cell);
    }

    public void incrementRunningCell() {
        int runningCellIndex = slicerQueue.indexOf(runningCell);
        if (runningCellIndex == slicerQueue.size() - 1) {
            runningCell = slicerQueue.getFirst();
            instructionsLeftInSlice = getTimeSliceForCell(runningCell);
            return;
        }
        runningCell = slicerQueue.get(runningCellIndex + 1);
        instructionsLeftInSlice = getTimeSliceForCell(runningCell);
    }

    public void addCell(Cell cell) {
        int runningCellIndex = slicerQueue.indexOf(runningCell);
        slicerQueue.add(runningCellIndex, cell);
    }

    public Cell removeCell(Cell cell) {
        if (cell == runningCell) {
            incrementRunningCell();
        }
        slicerQueue.remove(cell);
        return cell;
    }

    private int getTimeSliceForCell(Cell cell) {
        return (int) Math.pow(
                cell.getHighAllocatedMotherMemoryAddressExclusive() - cell.getLowAllocatedMotherMemoryAddressInclusive(),
                SLICER_POWER
        );
    }
}
