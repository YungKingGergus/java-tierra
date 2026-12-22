package org.example;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.example.Main.RAND;
import static org.example.TemplateUtils.breakInstructionListIntoTemplates;

@Getter
@Setter
public class CPU {
    private static final int INSTRUCTION_SEARCH_LENGTH = 200;
    private static final int COPY_MUT_RATE = 1750;
    private static final int INSTRUCTION_MUT_RATE = 100000;
    private long aX; //Address register one
    private long bX; //Address register two
    private long cX; //Numerical register one
    private long dX; //Numerical register two
    private int errorNum;
    private int stackPointer;
    private long[] stack;
    private long instructionPointer;
    private long allocatedMemoryLow;
    private long allocatedMemoryHigh;

    public CPU(long allocatedMemoryLow) {
        aX = 0;
        bX = 0;
        cX = 0;
        dX = 0;
        errorNum = 0;
        stackPointer = -1;
        stack = new long[10];
        instructionPointer = allocatedMemoryLow;
    }

    public void noOperationZero() {
        instructionPointer++;
    }

    public void noOperationOne() {
        instructionPointer++;
    }

    public void flipLowOrderBitOfCx() {
        if (RAND.nextInt(INSTRUCTION_MUT_RATE) == 0) {
            if (RAND.nextInt(2) == 0) {
                cX = cX ^ 2;
            }
        }
        else {
            cX = cX ^ 1;
        }
        instructionPointer++;
    }

    public void shiftCxLeft() {
        if (RAND.nextInt(INSTRUCTION_MUT_RATE) == 0) {
            if (RAND.nextInt(2) == 0) {
                cX = cX << 2;
            }
        }
        else {
            cX = cX << 1;
        }
        instructionPointer++;
    }

    public void zeroCx() {
        if (RAND.nextInt(INSTRUCTION_MUT_RATE) != 0) {
            cX = 0;
        }
        instructionPointer++;
    }

    public void execNextInstrIfCxEqualsZero() {
        if (cX == 0) {
            instructionPointer++;
        }
        else {
            instructionPointer += 2;
        }
    }

    public void subBxFromAxStoreInCx() {
        cX = aX - bX;
        if (RAND.nextInt(INSTRUCTION_MUT_RATE) == 0) {
            if (RAND.nextInt(2) == 0) {
                cX++;
            }
            else {
                cX--;
            }
        }
        instructionPointer++;
    }

    public void subCxFromAxStoreInAx() {
        aX = aX - cX;
        if (RAND.nextInt(INSTRUCTION_MUT_RATE) == 0) {
            if (RAND.nextInt(2) == 0) {
                aX++;
            }
            else {
                aX--;
            }
        }
        instructionPointer++;
    }

    public void incAx() {
        aX += 1;
        if (RAND.nextInt(INSTRUCTION_MUT_RATE) == 0) {
            aX -= 2;
        }
        instructionPointer++;
    }

    public void incBx() {
        bX += 1;
        if (RAND.nextInt(INSTRUCTION_MUT_RATE) == 0) {
            bX -= 2;
        }
        instructionPointer++;
    }

    public void decCx() {
        cX -= 1;
        if (RAND.nextInt(INSTRUCTION_MUT_RATE) == 0) {
            cX += 2;
        }
        instructionPointer++;
    }

    public void incCx() {
        cX += 1;
        if (RAND.nextInt(INSTRUCTION_MUT_RATE) == 0) {
            cX -= 2;
        }
        instructionPointer++;
    }

    public boolean pushAxOntoStack() {
        if (stackPointer >= stack.length - 1) {
            instructionPointer++;
            errorNum++;
            return false;
        }
        stackPointer++;
        stack[stackPointer] = aX;
        instructionPointer++;
        return true;
    }

    public boolean pushBxOntoStack() {
        if (stackPointer >= stack.length - 1) {
            instructionPointer++;
            errorNum++;
            return false;
        }
        stackPointer++;
        stack[stackPointer] = bX;
        instructionPointer++;
        return true;
    }

    public boolean pushCxOntoStack() {
        if (stackPointer >= stack.length - 1) {
            instructionPointer++;
            errorNum++;
            return false;
        }
        stackPointer++;
        stack[stackPointer] = cX;
        instructionPointer++;
        return true;
    }

    public boolean pushDxOntoStack() {
        if (stackPointer >= stack.length - 1) {
            instructionPointer++;
            errorNum++;
            return false;
        }
        stackPointer++;
        stack[stackPointer] = dX;
        instructionPointer++;
        return true;
    }

    public boolean popStackIntoAx() {
        if (stackPointer < 0) {
            instructionPointer++;
            errorNum++;
            return false;
        }
        aX = stack[stackPointer];
        stack[stackPointer--] = 0;
        instructionPointer++;
        return true;
    }

    public boolean popStackIntoBx() {
        if (stackPointer < 0) {
            instructionPointer++;
            errorNum++;
            return false;
        }
        bX = stack[stackPointer];
        stack[stackPointer--] = 0;
        instructionPointer++;
        return true;
    }

    public boolean popStackIntoCx() {
        if (stackPointer < 0) {
            instructionPointer++;
            errorNum++;
            return false;
        }
        cX = stack[stackPointer];
        stack[stackPointer--] = 0;
        instructionPointer++;
        return true;
    }

    public boolean popStackIntoDx() {
        if (stackPointer < 0) {
            instructionPointer++;
            errorNum++;
            return false;
        }
        dX = stack[stackPointer];
        stack[stackPointer--] = 0;
        instructionPointer++;
        return true;
    }

    //Searches in both directions for the template complementary to the template following the jump
    public boolean jumpToTemplate(MemoryManager memoryManager) {
        if (instructionPointer > memoryManager.getMainMemory().length || instructionPointer < 0) {
            instructionPointer++;
            errorNum++;
            return false;
        }
        long instructionPointerForward = instructionPointer + 1;
        List<String> template = new ArrayList<>();

        while (instructionPointerForward < memoryManager.getMainMemory().length) {
            if (
                    !"noOperationZero".equals(InstructionMapper.mapCodeToInstruction(memoryManager.getMainMemory()[(int) instructionPointerForward]))
                            && !"noOperationOne".equals(InstructionMapper.mapCodeToInstruction(memoryManager.getMainMemory()[(int) instructionPointerForward]))
            ) {
                break;
            }
            template.add(InstructionMapper.mapCodeToInstruction(memoryManager.getMainMemory()[(int) instructionPointerForward]));
            instructionPointerForward++;
        }

        if (template.isEmpty()) {
            instructionPointer++;
            errorNum++;
            return false;
        }

        List<InstrAndAddress> forwardInstructionList = new ArrayList<>();
        List<List<InstrAndAddress>> potentialComplementaryTemplateList;

        //Find complementary template following jump, if it exists, searching forward
        int instructionsSearched = 0;
        instructionPointerForward = instructionPointer + template.size() + 1;
        while (instructionPointerForward < memoryManager.getMainMemory().length && instructionsSearched < INSTRUCTION_SEARCH_LENGTH) {
            String instruction = InstructionMapper.mapCodeToInstruction(memoryManager.getMainMemory()[(int) instructionPointerForward]);
            forwardInstructionList.add(new InstrAndAddress(instruction, instructionPointerForward));

            instructionPointerForward++;
            instructionsSearched++;
        }

        potentialComplementaryTemplateList = breakInstructionListIntoTemplates(forwardInstructionList);
        long templateFoundAtForwardAddress = -1;

        for (List<InstrAndAddress> potentialComplement : potentialComplementaryTemplateList) {
            if (potentialComplement.size() < template.size()) {
                continue;
            }
            List<String> complementOfTemplate = TemplateUtils.complementOfTemplate(template);
            int endComplementTemplateIndex = TemplateUtils.templateContainsSubTemplate(
                    potentialComplement.stream().map(InstrAndAddress::getInstruction).toList(),
                    complementOfTemplate
            );
            if (endComplementTemplateIndex != -1) {
                templateFoundAtForwardAddress = potentialComplement.get(endComplementTemplateIndex - 1).getAddress() + 1;
                break;
            }
        }

        List<InstrAndAddress> backwardInstructionList = new ArrayList<>();

        //Find complementary template following jump, if it exists, searching backward
        instructionsSearched = 0;
        long instructionPointerBackward = instructionPointer - 1;
        while (instructionPointerBackward >= 0 && instructionsSearched < INSTRUCTION_SEARCH_LENGTH) {
            String instruction = InstructionMapper.mapCodeToInstruction(memoryManager.getMainMemory()[(int) instructionPointerBackward]);
            backwardInstructionList.add(new InstrAndAddress(instruction, instructionPointerBackward));

            instructionPointerBackward--;
            instructionsSearched++;
        }

        potentialComplementaryTemplateList = breakInstructionListIntoTemplates(backwardInstructionList);
        long templateFoundAtBackwardAddress = -1;

        for (List<InstrAndAddress> potentialComplement : potentialComplementaryTemplateList) {
            if (potentialComplement.size() < template.size()) {
                continue;
            }

            potentialComplement = potentialComplement.reversed();
            List<String> complementOfTemplate = TemplateUtils.complementOfTemplate(template);
            int endComplementTemplateIndex = TemplateUtils.templateContainsSubTemplate(
                    potentialComplement.stream().map(InstrAndAddress::getInstruction).toList(),
                    complementOfTemplate
            );
            if (endComplementTemplateIndex != -1) {
                templateFoundAtBackwardAddress = potentialComplement.get(endComplementTemplateIndex - 1).getAddress() + 1;
                break;
            }
        }

        if (templateFoundAtForwardAddress != -1 && templateFoundAtBackwardAddress == -1) {
            instructionPointer = templateFoundAtForwardAddress;
            return true;
        }

        if (templateFoundAtForwardAddress == -1 && templateFoundAtBackwardAddress != -1) {
            instructionPointer = templateFoundAtBackwardAddress;
            return true;
        }

        if (templateFoundAtForwardAddress != -1 && templateFoundAtBackwardAddress != -1) {
            instructionPointer = Math.abs(instructionPointer - templateFoundAtForwardAddress) <= Math.abs(instructionPointer - templateFoundAtBackwardAddress) ?
                    templateFoundAtForwardAddress : templateFoundAtBackwardAddress;
            return true;
        }

        instructionPointer++;
        errorNum++;
        return false;
    }

    //Searches backwards for the template complementary to the template following the jump
    public boolean jumpBackwardToTemplate(MemoryManager memoryManager) {
        if (instructionPointer > memoryManager.getMainMemory().length || instructionPointer < 0) {
            instructionPointer++;
            errorNum++;
            return false;
        }
        long instructionPointerForward = instructionPointer + 1;
        List<String> template = new ArrayList<>();

        while (instructionPointerForward < memoryManager.getMainMemory().length) {
            if (
                    !"noOperationZero".equals(InstructionMapper.mapCodeToInstruction(memoryManager.getMainMemory()[(int) instructionPointerForward]))
                            && !"noOperationOne".equals(InstructionMapper.mapCodeToInstruction(memoryManager.getMainMemory()[(int) instructionPointerForward]))
            ) {
                break;
            }
            template.add(InstructionMapper.mapCodeToInstruction(memoryManager.getMainMemory()[(int) instructionPointerForward]));
            instructionPointerForward++;
        }

        if (template.isEmpty()) {
            instructionPointer++;
            errorNum++;
            return false;
        }

        List<InstrAndAddress> backwardInstructionList = new ArrayList<>();

        //Find complementary template following jump, if it exists, searching backward
        int instructionsSearched = 0;
        long instructionPointerBackward = instructionPointer - 1;
        while (instructionPointerBackward >= 0 && instructionsSearched < INSTRUCTION_SEARCH_LENGTH) {
            String instruction = InstructionMapper.mapCodeToInstruction(memoryManager.getMainMemory()[(int) instructionPointerBackward]);
            backwardInstructionList.add(new InstrAndAddress(instruction, instructionPointerBackward));

            instructionPointerBackward--;
            instructionsSearched++;
        }

        List<List<InstrAndAddress>> potentialComplementaryTemplateList = breakInstructionListIntoTemplates(backwardInstructionList);

        for (List<InstrAndAddress> potentialComplement : potentialComplementaryTemplateList) {
            if (potentialComplement.size() < template.size()) {
                continue;
            }

            potentialComplement = potentialComplement.reversed();
            List<String> complementOfTemplate = TemplateUtils.complementOfTemplate(template);
            int endComplementTemplateIndex = TemplateUtils.templateContainsSubTemplate(
                    potentialComplement.stream().map(InstrAndAddress::getInstruction).toList(),
                    complementOfTemplate
            );
            if (endComplementTemplateIndex != -1) {
                instructionPointer = potentialComplement.get(endComplementTemplateIndex - 1).getAddress() + 1;
                return true;
            }
        }

        instructionPointer++;
        errorNum++;
        return false;
    }

    //Push instructionPointer onto stack and jump to template complementary to the template following the call
    public boolean callProcedure(MemoryManager memoryManager) {
        boolean success = pushInstructionPointerOntoStack();
        if (!success) {
            instructionPointer++;
            errorNum++;
            return false;
        }
        return jumpToTemplate(memoryManager);
    }

    private boolean pushInstructionPointerOntoStack() {
        if (stackPointer >= stack.length - 1) {
            errorNum++;
            return false;
        }
        stackPointer++;
        stack[stackPointer] = instructionPointer;
        return true;
    }

    //Pop stack into instruction pointer and resume execution
    public boolean returnFromProcedure() {
        boolean success = popStackIntoInstructionPointer();
        if (!success) {
            instructionPointer++;
            errorNum++;
            return false;
        }
        instructionPointer += 1;
        return true;
    }

    private boolean popStackIntoInstructionPointer() {
        if (stackPointer < 0) {
            errorNum++;
            return false;
        }
        instructionPointer = stack[stackPointer];
        stack[stackPointer--] = 0;
        return true;
    }

    public void moveCxToDx() {
        dX = cX;
        instructionPointer++;
    }

    public void moveAxToBx() {
        bX = aX;
        instructionPointer++;
    }

    public boolean moveInstrAtAddressInBxToAddressInAx(Cell cell, MemoryManager memoryManager) {
        boolean addressInAxFallsOutsideMotherMemoryRange = aX < cell.getLowAllocatedMotherMemoryAddressInclusive() || aX >= cell.getHighAllocatedMotherMemoryAddressExclusive();
        boolean addressInAxFallsOutsideDaughterMemoryRange = aX < cell.getLowAllocatedDaughterMemoryAddressInclusive() || aX >= cell.getHighAllocatedDaughterMemoryAddressExclusive();
        if (bX >= memoryManager.getMainMemory().length || bX < 0
                || aX >= memoryManager.getMainMemory().length || aX < 0
                || (addressInAxFallsOutsideMotherMemoryRange && addressInAxFallsOutsideDaughterMemoryRange)
        ) {
            instructionPointer++;
            errorNum++;
            return false;
        }

        long instructionAtAddressInBx = memoryManager.getMainMemory()[(int) bX];

        if (RAND.nextInt(COPY_MUT_RATE) == 0) {
            instructionAtAddressInBx = RAND.nextInt(32);
        }

        try {
            memoryManager.getMainMemory()[(int) aX] = instructionAtAddressInBx;
        }
        catch (Exception e) {
            System.out.println();
        }

        instructionPointer++;
        return true;
    }

    //Moves address of nearest complement template (either direction) to ax
    public boolean addressOfNearestComplementTemplateToAx(MemoryManager memoryManager) {
        long instructionPointerFormer = instructionPointer;
        boolean success = jumpToTemplate(memoryManager);
        if (!success) {
            errorNum++;
            return false;
        }
        aX = instructionPointer;
        instructionPointer = instructionPointerFormer + 1;
        return true;
    }

    //Moves address of nearest complement template, searching backwards, to ax
    public boolean addressBackwardOfNearestComplementTemplateToAx(MemoryManager memoryManager) {
        long instructionPointerFormer = instructionPointer;
        boolean success = jumpBackwardToTemplate(memoryManager);
        if (!success) {
            errorNum++;
            return false;
        }
        aX = instructionPointer;
        instructionPointer = instructionPointerFormer + 1;
        return true;
    }

    //Moves address of nearest complement template, searching forward, to ax
    public boolean addressForwardOfNearestComplementTemplateToAx(MemoryManager memoryManager) {
        long instructionPointerFormer = instructionPointer;
        boolean success = jumpForwardToTemplate(memoryManager);
        if (!success) {
            errorNum++;
            return false;
        }
        aX = instructionPointer;
        instructionPointer = instructionPointerFormer + 1;
        return true;
    }

    private boolean jumpForwardToTemplate(MemoryManager memoryManager) {
        if (instructionPointer > memoryManager.getMainMemory().length || instructionPointer < 0) {
            instructionPointer++;
            errorNum++;
            return false;
        }
        long instructionPointerForward = instructionPointer + 1;
        List<String> template = new ArrayList<>();

        while (instructionPointerForward < memoryManager.getMainMemory().length) {
            if (
                    !"noOperationZero".equals(InstructionMapper.mapCodeToInstruction(memoryManager.getMainMemory()[(int) instructionPointerForward]))
                            && !"noOperationOne".equals(InstructionMapper.mapCodeToInstruction(memoryManager.getMainMemory()[(int) instructionPointerForward]))
            ) {
                break;
            }
            template.add(InstructionMapper.mapCodeToInstruction(memoryManager.getMainMemory()[(int) instructionPointerForward]));
            instructionPointerForward++;
        }

        if (template.isEmpty()) {
            instructionPointer++;
            errorNum++;
            return false;
        }

        List<InstrAndAddress> forwardInstructionList = new ArrayList<>();
        List<List<InstrAndAddress>> potentialComplementaryTemplateList;

        //Find complementary template following jump, if it exists, searching forward
        int instructionsSearched = 0;
        instructionPointerForward = instructionPointer + template.size() + 1;
        while (instructionPointerForward < memoryManager.getMainMemory().length && instructionsSearched < INSTRUCTION_SEARCH_LENGTH) {
            String instruction = InstructionMapper.mapCodeToInstruction(memoryManager.getMainMemory()[(int) instructionPointerForward]);
            forwardInstructionList.add(new InstrAndAddress(instruction, instructionPointerForward));

            instructionPointerForward++;
            instructionsSearched++;
        }

        potentialComplementaryTemplateList = breakInstructionListIntoTemplates(forwardInstructionList);

        for (List<InstrAndAddress> potentialComplement : potentialComplementaryTemplateList) {
            if (potentialComplement.size() < template.size()) {
                continue;
            }
            List<String> complementOfTemplate = TemplateUtils.complementOfTemplate(template);
            int endComplementTemplateIndex = TemplateUtils.templateContainsSubTemplate(
                    potentialComplement.stream().map(InstrAndAddress::getInstruction).toList(),
                    complementOfTemplate
            );
            if (endComplementTemplateIndex != -1) {
                instructionPointer = potentialComplement.get(endComplementTemplateIndex - 1).getAddress() + 1;
                return true;
            }
        }

        instructionPointer++;
        errorNum++;
        return false;
    }

    public boolean allocateDaughterMemoryBlockOfSizeSpecifiedByCx(Cell cell, MemoryManager memoryManager) {
        if (cX <= 0 || cell.getHighAllocatedDaughterMemoryAddressExclusive() != -1 || cell.getLowAllocatedDaughterMemoryAddressInclusive() != -1) {
            instructionPointer++;
            errorNum++;
            return false;
        }
        boolean successfulAllocation = memoryManager.allocateMemory(cell, (int) cX, false);
        if (successfulAllocation) {
            aX = cell.getLowAllocatedDaughterMemoryAddressInclusive();
            if (aX == -1) {
                System.out.println();
            }
        }

        instructionPointer++;
        return successfulAllocation;
    }

    public boolean divide(Cell cell, CellManager cellManager, ReaperQueue reaperQueue, TimeSlicer timeSlicer, MemoryManager memoryManager) {
        if (cell.getLowAllocatedDaughterMemoryAddressInclusive() == -1
                || cell.getHighAllocatedDaughterMemoryAddressExclusive() == -1) {
            instructionPointer++;
            errorNum++;
            return false;
        }

        Cell daughterCell = new Cell(new Date());
        daughterCell.setLowAllocatedMotherMemoryAddressInclusive(cell.getLowAllocatedDaughterMemoryAddressInclusive());
        daughterCell.setHighAllocatedMotherMemoryAddressExclusive(cell.getHighAllocatedDaughterMemoryAddressExclusive());
        cell.setLowAllocatedDaughterMemoryAddressInclusive(-1);
        cell.setHighAllocatedDaughterMemoryAddressExclusive(-1);
        CPU cpu = new CPU(daughterCell.getLowAllocatedMotherMemoryAddressInclusive());
        daughterCell.setCpu(cpu);
        cellManager.addCell(daughterCell, memoryManager);
        reaperQueue.addCell(daughterCell);
        timeSlicer.addCell(daughterCell);
        daughterCell.setParent(cell);

        instructionPointer++;
        return true;
    }
}
