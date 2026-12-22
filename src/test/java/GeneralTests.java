import org.example.CPU;
import org.example.Cell;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class GeneralTests {
    @Test
    public void test() {
        long num = 10 << 1;
        assertEquals(20, num);

        num = 9223372036854775807L;
        num++;
        assertEquals(-9223372036854775808L, num);
        num--;


        num = 4;
        num = num ^ 1;
        assertEquals(5, num);
    }

    @Test
    public void testCellTree() {
        List<Cell> cellList = new ArrayList<>();

        Cell cellA = new Cell();
        CPU cpuA = new CPU(0);
        cpuA.setErrorNum(1);
        cellA.setCpu(cpuA);

        Cell cellB = new Cell();
        CPU cpuB = new CPU(0);
        cpuB.setErrorNum(0);
        cellB.setCpu(cpuB);

        Cell cellC = new Cell();
        CPU cpuC = new CPU(0);
        cpuC.setErrorNum(2);
        cellC.setCpu(cpuC);

        Cell cellD = new Cell();
        CPU cpuD = new CPU(0);
        cpuD.setErrorNum(-1);
        cellD.setCpu(cpuD);

        cellList.add(cellA);
        cellList.add(cellB);
        cellList.add(cellC);
        cellList.add(cellD);

        cellList.sort(Comparator.comparingInt(c -> c.getCpu().getErrorNum()));
        cellList = cellList.reversed();

        assertEquals(cellC, cellList.getFirst());
        assertEquals(cellD, cellList.getLast());
    }
}
