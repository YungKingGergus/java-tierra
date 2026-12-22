package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.*;

import static org.example.InstructionMapper.mapCodeToInstruction;

@Getter
@Setter
public class CellManager {
    private List<Cell> cellList;
    private Map<String, GenomeOccurrenceValue> genomeOccurrenceMap;

    public CellManager() {
        cellList = new ArrayList<>();
        genomeOccurrenceMap = new HashMap<>();
    }

    public void addCell(Cell cell, MemoryManager memoryManager) {
        cellList.add(cell);
        updateGenomeOccurrenceMap(cell, memoryManager);
    }

    public void removeCell(Cell cell) {
        cellList.remove(cell);
    }

    private void updateGenomeOccurrenceMap(Cell cell, MemoryManager memoryManager) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = cell.getLowAllocatedMotherMemoryAddressInclusive(); i < cell.getHighAllocatedMotherMemoryAddressExclusive(); i++) {
            stringBuilder.append(mapCodeToInstruction(memoryManager.getMainMemory()[i])).append("::");
        }

        String key = stringBuilder.toString();

        if (genomeOccurrenceMap.get(key) == null) {
            GenomeOccurrenceValue genomeOccurrenceValue = new GenomeOccurrenceValue();
            genomeOccurrenceValue.getCellList().add(cell);
            genomeOccurrenceMap.put(key, genomeOccurrenceValue);
        }
        else {
            genomeOccurrenceMap.get(key).getCellList().add(cell);
        }

        for (Map.Entry<String, GenomeOccurrenceValue> entry : genomeOccurrenceMap.entrySet()) {
            boolean speciesExtinct = true;
            for (Cell candidate : entry.getValue().getCellList()) {
                if (cellList.stream().anyMatch(livingCell -> livingCell == candidate)) {
                    entry.getValue().setExtinct(false);
                    speciesExtinct = false;
                    break;
                }
            }
            if (speciesExtinct) {
                entry.getValue().setExtinct(true);
            }
        }
    }

    public GenomeOccurrenceValue getValueFromGenomeOccurrenceMap(Cell cell, MemoryManager memoryManager) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = cell.getLowAllocatedMotherMemoryAddressInclusive(); i < cell.getHighAllocatedMotherMemoryAddressExclusive(); i++) {
            stringBuilder.append(mapCodeToInstruction(memoryManager.getMainMemory()[i])).append("::");
        }

        String key = stringBuilder.toString();

        return genomeOccurrenceMap.get(key);
    }

    /*public Cell doReaperEvaluation(MemoryManager memoryManager) {
        if (memoryManager.getAllocatedAddresses().size() < REAPER_THRESHOLD) {
            return null;
        }

        if (cellList.size() == 1) {
            System.out.println("Tierra sim died");
            System.exit(1);
        }

        Cell cellToRemove = cellList.stream().sorted(Comparator.comparingInt(c -> c.getCpu().getErrorNum())).toList().getLast();
        cellList.remove(cellToRemove);
        memoryManager.deallocateMemory(cellToRemove);
        return cellToRemove;
    }

    public void updateRunningCell() {
        if (timeLeftInTimeSlice > 0) {
            return;
        }

        Cell currCell = runningCell;
        if (cellList.indexOf(runningCell) == cellList.size() - 1) {
            runningCell = cellList.getFirst();
        }
        else {
            runningCell = cellList.get(cellList.indexOf(runningCell) + 1);
        }
        if (currCell != runningCell) {
            //System.out.println("Running cell updated");
        }
        timeLeftInTimeSlice = getTimeSliceForCell(runningCell);
    }

    public int getTimeSliceForCell(Cell cell) {
        return (int) Math.pow(
                cell.getHighAllocatedMotherMemoryAddressExclusive() - cell.getLowAllocatedMotherMemoryAddressInclusive(),
                SLICER_POWER
        );
    }

    public void decrementTimeLeftInSlice() {
        timeLeftInTimeSlice -= 1;
    }*/
}
