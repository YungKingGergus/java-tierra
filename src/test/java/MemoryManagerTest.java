import org.example.Cell;
import org.example.MemoryManager;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.Assert.assertEquals;

public class MemoryManagerTest {
    @Test
    public void testAllocationOfTwentyWords() {
        MemoryManager memoryManager = new MemoryManager();
        Cell cell = new Cell();
        memoryManager.allocateMemory(cell, 10, true);
        memoryManager.allocateMemory(cell, 10, false);

        assertEquals(20, memoryManager.getAllocatedAddresses().size());
        assertEquals(0, cell.getLowAllocatedMotherMemoryAddressInclusive());
        assertEquals(10, cell.getHighAllocatedMotherMemoryAddressExclusive());
        assertEquals(10, cell.getLowAllocatedDaughterMemoryAddressInclusive());
        assertEquals(20, cell.getHighAllocatedDaughterMemoryAddressExclusive());
    }

    @Test
    public void testAllocationOfAllWords() {
        MemoryManager memoryManager = new MemoryManager();
        Cell cell = new Cell();
        memoryManager.allocateMemory(cell, 124990, true);
        memoryManager.allocateMemory(cell, 10, false);

        assertEquals(125000, memoryManager.getAllocatedAddresses().size());
        assertEquals(0, cell.getLowAllocatedMotherMemoryAddressInclusive());
        assertEquals(124990, cell.getHighAllocatedMotherMemoryAddressExclusive());
        assertEquals(124990, cell.getLowAllocatedDaughterMemoryAddressInclusive());
        assertEquals(125000, cell.getHighAllocatedDaughterMemoryAddressExclusive());
    }

    @Test
    public void testRandomMemoryAllocation() {
        Random rand = new Random();
        MemoryManager memoryManager = new MemoryManager();
        List<Cell> cellList = new ArrayList<>();

        Cell cell = new Cell();
        cellList.add(cell);
        boolean couldAllocate = memoryManager.allocateMemory(cell, rand.nextInt(300), true);

        while (couldAllocate) {
            Cell otherCell = new Cell();
            cellList.add(otherCell);
            couldAllocate = memoryManager.allocateMemory(otherCell, rand.nextInt(300), true);
        }
    }

    @Test
    public void testRandomMemoryAllocationAndThenDeallocation() {
        Random rand = new Random();
        MemoryManager memoryManager = new MemoryManager();
        List<Cell> cellList = new ArrayList<>();

        Cell cellOne = new Cell();
        cellList.add(cellOne);
        boolean couldAllocate = memoryManager.allocateMemory(cellOne, rand.nextInt(300), true);

        while (couldAllocate) {
            Cell otherCell = new Cell();
            cellList.add(otherCell);
            couldAllocate = memoryManager.allocateMemory(otherCell, rand.nextInt(300), true);
        }

        for (Cell cell : cellList) {
            memoryManager.deallocateMemory(cell);
        }

        assertEquals(0, memoryManager.getAllocatedAddresses().size());
    }

    @Test
    public void testFragmentationDoesNotBreakMemory() {
        Random rand = new Random();
        MemoryManager memoryManager = new MemoryManager();
        List<Cell> cellList = new ArrayList<>();

        for (int i = 0; i < 1000; i++) {
            cellList.add(new Cell());
        }

        for (int i = 0; i < 20; i++) {
            for (Cell cell : cellList) {
                memoryManager.allocateMemory(cell, rand.nextInt(300), true);
            }

            for (Cell cell : cellList) {
                if (rand.nextBoolean()) {
                    memoryManager.deallocateMemory(cell);
                }
            }
        }
    }
}
