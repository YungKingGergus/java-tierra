package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.Comparator;
import java.util.Date;

import static org.example.Executor.executeInstruction;

@Getter
@Setter
public class Tierra {
    private static final int REAPER_THRESHOLD = 100000;
    private CellManager cellManager;
    private MemoryManager memoryManager;
    private TimeSlicer timeSlicer;
    private ReaperQueue reaperQueue;
    private SimulationGraphics simulationGraphics;


    public Tierra() {}

    /*private void initializeTierra() {
        cellManager = new CellManager();
        memoryManager = new MemoryManager();
        cellManager.initializeCellList(memoryManager);
    }*/


    //TODO: Fix this tomorrow
    public void runTierra(int numInstructions, boolean graphicsEnabled) {
        //Determine running cell
        //Execute instruction for running cell
        //Decrement time slice for running cell
        //Reap cells if threshold reached
        //Update running cell

        cellManager = new CellManager();
        memoryManager = new MemoryManager();
        cellManager.addCell(AncestorCellInitializer.initializeAncestorCell(memoryManager), memoryManager);
        timeSlicer = new TimeSlicer(cellManager.getCellList().getFirst());
        reaperQueue = new ReaperQueue(cellManager.getCellList().getFirst());
        if (graphicsEnabled) {
            simulationGraphics = new SimulationGraphics(1000, 800);
            simulationGraphics.timeStep(cellManager, memoryManager);
        }

        for (int i = 0; i < numInstructions; i++) {
            int population = cellManager.getCellList().size();
            //System.out.println(cellManager.getCellList().size());
            //System.out.println("Allocated words: " + memoryManager.getAllocatedAddresses().size());
            if (timeSlicer.getRunningCell() == null) {
                System.out.println("Extinction");
                System.exit(1);
            }
            /*if (timeSlicer.getRunningCell().getHighAllocatedMotherMemoryAddressExclusive()
                    - timeSlicer.getRunningCell().getLowAllocatedMotherMemoryAddressInclusive() != 80) {
                System.out.println("Mutation has occurred. ");
            }*/
            executeInstruction(timeSlicer.getRunningCell(), memoryManager, cellManager, reaperQueue, timeSlicer);
            if (timeSlicer.getInstructionsLeftInSlice() <= 0) {
                timeSlicer.incrementRunningCell();
                /*System.out.println("Instructions in running cell: " +
                        (timeSlicer.getRunningCell().getHighAllocatedMotherMemoryAddressExclusive()
                        - timeSlicer.getRunningCell().getLowAllocatedMotherMemoryAddressInclusive()));*/
                //System.out.println("Errors in running cell: " + timeSlicer.getRunningCell().getCpu().getErrorNum());
            }
            if (memoryManager.getAllocatedAddresses().size() >= REAPER_THRESHOLD) {
                Cell removedCell = timeSlicer.removeCell(timeSlicer.getRunningCell());
                removedCell.setDeathDate(new Date());
                memoryManager.deallocateMemory(removedCell);
                cellManager.removeCell(removedCell);
            }

            /*if (cellManager.getGenomeOccurrenceMap().size() > 50) {
                System.out.println();
            }*/

            if (population != cellManager.getCellList().size() && graphicsEnabled) {
                simulationGraphics.timeStep(cellManager, memoryManager);
            }

            if (i % 10000 == 0) {
                System.out.print("Population size: " + cellManager.getCellList().size());
                System.out.print(", ");
                double extinctSpecies = cellManager.getGenomeOccurrenceMap().values().stream()
                        .filter(GenomeOccurrenceValue::isExtinct).toList().size();
                System.out.print((extinctSpecies / cellManager.getGenomeOccurrenceMap().size()) * 100 + "% of all species extinct");
                System.out.print(", " + cellManager.getGenomeOccurrenceMap().size() + " documented species");
                System.out.print(", ");
                Cell cellFromMostNumerousSpecies = cellManager.getGenomeOccurrenceMap().values()
                        .stream().filter(genomeOccurrenceValue -> !genomeOccurrenceValue.isExtinct())
                        .sorted(Comparator.comparingInt(g -> g.getCellList().size()))
                        .toList().getLast().getCellList().getFirst();
                System.out.print("Instructions in most numerous living species: ");
                System.out.print(cellFromMostNumerousSpecies.getHighAllocatedMotherMemoryAddressExclusive()
                        - cellFromMostNumerousSpecies.getLowAllocatedMotherMemoryAddressInclusive()
                );
                System.out.print(", ");
                System.out.println("Instructions executed: " + i);
            }
        }

        /*initializeTierra();

        Cell runningCell;
        for (int i = 0; i < numInstructions; i++) {
            runningCell = cellManager.getRunningCell();
            executeInstruction(runningCell, memoryManager, cellManager);
            cellManager.decrementTimeLeftInSlice();
            Cell cellToRemove = cellManager.doReaperEvaluation(memoryManager);
            if (cellToRemove == null) {
                cellManager.updateRunningCell();
            }
            else {
                System.out.println("Cell List Size: " + cellManager.getCellList().size());
                if (cellManager.getCellList().indexOf(cellToRemove) == cellManager.getCellList().size() - 1) {
                    runningCell = cellManager.getCellList().getFirst();
                }
                else {
                    runningCell = cellManager.getCellList().get(cellManager.getCellList().indexOf(runningCell) + 1);
                }
                //System.out.println("Running cell updated" + ", " + i);
                cellManager.setTimeLeftInTimeSlice(cellManager.getTimeSliceForCell(runningCell));
            }
        }*/
    }
}
