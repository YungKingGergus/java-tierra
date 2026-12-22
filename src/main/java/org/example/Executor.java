package org.example;

import static org.example.Main.RAND;

public class Executor {
    private static final int MEMORY_MUT_RATE = 10000;
    public static void executeInstruction(
            Cell cell,
            MemoryManager memoryManager,
            CellManager cellManager,
            ReaperQueue reaperQueue,
            TimeSlicer timeSlicer
    ) {
        if (cell.getCpu().getInstructionPointer() >= memoryManager.getMainMemory().length) {
            cell.getCpu().setInstructionPointer(cell.getCpu().getInstructionPointer() % memoryManager.getMainMemory().length);
        }
        if (cell.getCpu().getInstructionPointer() < 0) {
            cell.getCpu().setInstructionPointer(
                    memoryManager.getMainMemory().length + (cell.getCpu().getInstructionPointer() % memoryManager.getMainMemory().length)
            );
        }
        long code = memoryManager.getMainMemory()[(int) cell.getCpu().getInstructionPointer()];
        if (code == 0) {
            //return "noOperationZero";
            cell.getCpu().noOperationZero();
        }
        else if (code == 1) {
            //return "noOperationOne";
            cell.getCpu().noOperationOne();
        }
        else if (code == 2) {
            //return "flipLowOrderBitOfCx";
            cell.getCpu().flipLowOrderBitOfCx();
        }
        else if (code == 3) {
            //return "shiftCxLeft";
            cell.getCpu().shiftCxLeft();
        }
        else if (code == 4) {
            //return "zeroCx";
            cell.getCpu().zeroCx();
        }
        else if (code == 5) {
            //return "execNextInstrIfCxEqualsZero";
            cell.getCpu().execNextInstrIfCxEqualsZero();
        }
        else if (code == 6) {
            //return "subBxFromAxStoreInCx";
            cell.getCpu().subBxFromAxStoreInCx();
        }
        else if (code == 7) {
            //return "subCxFromAxStoreInAx";
            cell.getCpu().subCxFromAxStoreInAx();
        }
        else if (code == 8) {
            //return "incAx";
            cell.getCpu().incAx();
        }
        else if (code == 9) {
            //return "incBx";
            cell.getCpu().incBx();
        }
        else if (code == 10) {
            //return "decCx";
            cell.getCpu().decCx();
        }
        else if (code == 11) {
            //return "incCx";
            cell.getCpu().incCx();
        }
        else if (code == 12) {
            //return "pushAxOntoStack";
            cell.getCpu().pushAxOntoStack();
        }
        else if (code == 13) {
            //return "pushBxOntoStack";
            cell.getCpu().pushBxOntoStack();
        }
        else if (code == 14) {
            //return "pushCxOntoStack";
            cell.getCpu().pushCxOntoStack();
        }
        else if (code == 15) {
            //return "pushDxOntoStack";
            cell.getCpu().pushDxOntoStack();
        }
        else if (code == 16) {
            //return "popStackIntoAx";
            cell.getCpu().popStackIntoAx();
        }
        else if (code == 17) {
            //return "popStackIntoBx";
            cell.getCpu().popStackIntoBx();
        }
        else if (code == 18) {
            //return "popStackIntoCx";
            cell.getCpu().popStackIntoCx();
        }
        else if (code == 19) {
            //return "popStackIntoDx";
            cell.getCpu().popStackIntoDx();
        }
        else if (code == 20) {
            //return "jumpToTemplate";
            cell.getCpu().jumpToTemplate(memoryManager);
        }
        else if (code == 21) {
            //return "jumpBackwardToTemplate";
            cell.getCpu().jumpBackwardToTemplate(memoryManager);
        }
        else if (code == 22) {
            //return "callProcedure";
            cell.getCpu().callProcedure(memoryManager);
        }
        else if (code == 23) {
            //return "returnFromProcedure";
            cell.getCpu().returnFromProcedure();
        }
        else if (code == 24) {
            //return "moveCxToDx";
            cell.getCpu().moveCxToDx();
        }
        else if (code == 25) {
            //return "moveAxToBx";
            cell.getCpu().moveAxToBx();
        }
        else if (code == 26) {
            //return "moveInstrAtAddressInBxToAddressInAx";
            cell.getCpu().moveInstrAtAddressInBxToAddressInAx(cell, memoryManager);
        }
        else if (code == 27) {
            //return "addressOfNearestComplementTemplateToAx";
            cell.getCpu().addressOfNearestComplementTemplateToAx(memoryManager);
        }
        else if (code == 28) {
            //return "addressBackwardOfNearestComplementTemplateToAx";
            cell.getCpu().addressBackwardOfNearestComplementTemplateToAx(memoryManager);
        }
        else if (code == 29) {
            //return "addressForwardOfNearestComplementTemplateToAx";
            cell.getCpu().addressForwardOfNearestComplementTemplateToAx(memoryManager);
        }
        else if (code == 30) {
            //return "allocateDaughterMemoryBlockOfSizeSpecifiedByCx";
            cell.getCpu().allocateDaughterMemoryBlockOfSizeSpecifiedByCx(cell, memoryManager);
        }
        else if (code == 31) {
            cell.getCpu().divide(cell, cellManager, reaperQueue, timeSlicer, memoryManager);
        }
        else {
            cell.getCpu().setInstructionPointer(cell.getCpu().getInstructionPointer() + 1);
            cell.getCpu().setErrorNum(cell.getCpu().getErrorNum() + 1);
        }

        if (RAND.nextInt(MEMORY_MUT_RATE) == 0) {
            int memoryLocation = RAND.nextInt(memoryManager.getMainMemory().length);
            //long pow = RAND.nextInt(-63, 64);
            long flipNum;
            long newNum;
            if (RAND.nextInt(2) == 0) {
                flipNum = (long) Math.pow(2, RAND.nextInt(5));
                memoryManager.getMainMemory()[memoryLocation] = memoryManager.getMainMemory()[memoryLocation] ^ flipNum;
            }
            else {
                newNum = RAND.nextInt(32);
                memoryManager.getMainMemory()[memoryLocation] = newNum;
            }
            /*if (pow == 63) {
                flipNum = 9223372036854775807L;
            }
            else {
                flipNum = (long) Math.pow(2, pow);
            }*/
            //memoryManager.getMainMemory()[memoryLocation] = memoryManager.getMainMemory()[memoryLocation] ^ flipNum;
        }

        reaperQueue.reorderQueue();
        timeSlicer.setInstructionsLeftInSlice(timeSlicer.getInstructionsLeftInSlice() - 1);
    }
}
