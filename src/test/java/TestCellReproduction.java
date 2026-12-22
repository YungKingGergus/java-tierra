import org.example.*;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestCellReproduction {
    @Test
    public void testMotherCellMakesDaughterCopy() {
        MemoryManager memoryManager = new MemoryManager();
        CellManager cellManager = new CellManager();
        Cell ancestorCell = AncestorCellInitializer.initializeAncestorCell(memoryManager);
        ReaperQueue reaperQueue = new ReaperQueue(ancestorCell);
        TimeSlicer timeSlicer = new TimeSlicer(ancestorCell);

        for (int i = 0; i < 1000; i++) {
            if (!cellManager.getCellList().isEmpty()) {
                break;
            }
            Executor.executeInstruction(ancestorCell, memoryManager, cellManager, reaperQueue, timeSlicer);
        }

        int runningMother = 0;
        int endingMotherExclusive = 80;
        int runningDaughter = 80;
        int endingDaughterExclusive = 160;

        while (runningMother < endingMotherExclusive) {
            assertEquals(memoryManager.getMainMemory()[runningMother++], memoryManager.getMainMemory()[runningDaughter++]);
        }

        for (int i = 0; i < 1000; i++) {
            if (cellManager.getCellList().size() == 2) {
                break;
            }
            Executor.executeInstruction(cellManager.getCellList().getFirst(), memoryManager, cellManager, reaperQueue, timeSlicer);
        }

        runningMother = 80;
        endingMotherExclusive = 160;
        runningDaughter = 160;
        endingDaughterExclusive = 240;

        while (runningMother < endingMotherExclusive) {
            assertEquals(memoryManager.getMainMemory()[runningMother++], memoryManager.getMainMemory()[runningDaughter++]);
        }
    }
}
