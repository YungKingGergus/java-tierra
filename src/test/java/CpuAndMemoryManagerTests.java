import org.example.CPU;
import org.example.Cell;
import org.example.MemoryManager;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CpuAndMemoryManagerTests {
    @Test
    public void testMoveInstrAtAddressInBxToAddressInAx() {
        CPU cpu = new CPU(0);
        MemoryManager memoryManager = new MemoryManager();
        memoryManager.getMainMemory()[500] = 12345;
        cpu.setBX(500);
        cpu.setAX(750);
        Cell cell = new Cell();
        cell.setLowAllocatedMotherMemoryAddressInclusive(0);
        cell.setHighAllocatedMotherMemoryAddressExclusive(125000);
        cell.setCpu(cpu);
        cpu.moveInstrAtAddressInBxToAddressInAx(cell, memoryManager);

        assertEquals(12345, memoryManager.getMainMemory()[750]);
    }
}
