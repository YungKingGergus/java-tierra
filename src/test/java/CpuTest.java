import org.example.CPU;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

public class CpuTest {
    @Test
    public void pushAxOntoStack() {
        CPU cpu = new CPU(0);
        cpu.setAX(1);
        cpu.pushAxOntoStack();
        assertEquals(1, cpu.getStack()[0]);
        assertEquals(0, cpu.getStackPointer());
    }

    @Test
    public void pushAxOntoStackTop() {
        CPU cpu = new CPU(0);
        cpu.setAX(1);
        cpu.setStackPointer(8);
        cpu.pushAxOntoStack();
        assertEquals(1, cpu.getStack()[9]);
        assertEquals(9, cpu.getStackPointer());
    }

    @Test
    public void pushAxOntoStackBottom() {
        CPU cpu = new CPU(0);
        cpu.setAX(1);
        cpu.setStackPointer(-1);
        cpu.pushAxOntoStack();
        assertEquals(1, cpu.getStack()[0]);
        assertEquals(0, cpu.getStackPointer());
    }

    @Test
    public void pushAxOntoStackShouldFailOutOfBounds() {
        CPU cpu = new CPU(0);
        cpu.setAX(1);
        cpu.setStackPointer(9);
        boolean succeeded = cpu.pushAxOntoStack();
        assertFalse(succeeded);
        assertEquals(9, cpu.getStackPointer());
    }

    @Test
    public void popStackIntoAx() {
        CPU cpu = new CPU(0);
        cpu.getStack()[1] = 1;
        cpu.setStackPointer(1);
        cpu.popStackIntoAx();
        assertEquals(1, cpu.getAX());
        assertEquals(0, cpu.getStackPointer());
    }

    @Test
    public void popTopStackIntoAx() {
        CPU cpu = new CPU(0);
        cpu.getStack()[9] = 1;
        cpu.setStackPointer(9);
        cpu.popStackIntoAx();
        assertEquals(1, cpu.getAX());
        assertEquals(8, cpu.getStackPointer());
    }

    @Test
    public void popBottomStackIntoAx() {
        CPU cpu = new CPU(0);
        cpu.getStack()[0] = 1;
        cpu.setStackPointer(0);
        cpu.popStackIntoAx();
        assertEquals(1, cpu.getAX());
        assertEquals(-1, cpu.getStackPointer());
    }

    @Test
    public void popStackIntoAxShouldFailOutOfBounds() {
        CPU cpu = new CPU(0);
        cpu.setStackPointer(-1);
        boolean succeeded = cpu.popStackIntoAx();
        assertFalse(succeeded);
        assertEquals(-1, cpu.getStackPointer());
    }
}
