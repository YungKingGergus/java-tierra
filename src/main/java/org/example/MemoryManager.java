package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.example.Main.RAND;

@Getter
@Setter
public class MemoryManager {
    private static final int WORD_LENGTH = 64; //64 bit words
    private static final int NUM_WORDS = 125000;
    private Set<Integer> allocatedAddresses;
    private long[] mainMemory;

    public MemoryManager() {
        allocatedAddresses = new HashSet<>();
        mainMemory = new long[NUM_WORDS];
        for (int i = 0; i < mainMemory.length; i++) {
            mainMemory[i] = RAND.nextInt(32);
        }
    }

    public boolean allocateMemory(Cell cell, int numWords, boolean motherAllocation) {
        if (numWords <= 0) {
            return false;
        }
        int consecutiveFreeAddresses = 0;
        for (int address = 0; address <= NUM_WORDS; address++) {
            if (allocatedAddresses.contains(address + consecutiveFreeAddresses)) {
                consecutiveFreeAddresses = 0;
                continue;
            }
            if (consecutiveFreeAddresses == numWords) {
                for (int i = address - 1; i >= address - numWords; i--) {
                    allocatedAddresses.add(i);
                }
                if (allocatedAddresses.size() > NUM_WORDS) {
                    System.out.println("Memory allocator attempted to allocate more memory than available.");
                }
                if (motherAllocation) {
                    cell.setLowAllocatedMotherMemoryAddressInclusive(address - numWords);
                    cell.setHighAllocatedMotherMemoryAddressExclusive(address);
                }
                else {
                    cell.setLowAllocatedDaughterMemoryAddressInclusive(address - numWords);
                    cell.setHighAllocatedDaughterMemoryAddressExclusive(address);
                }
                return true;
            }
            consecutiveFreeAddresses++;
        }
        //System.out.println("Unable to allocate memory");
        return false;
    }

    public void deallocateMemory(Cell cell) {
        for (
                int address = cell.getLowAllocatedMotherMemoryAddressInclusive();
                address < cell.getHighAllocatedMotherMemoryAddressExclusive();
                address++
        ) {
            allocatedAddresses.remove(address);
        }
        cell.setLowAllocatedMotherMemoryAddressInclusive(-1);
        cell.setHighAllocatedMotherMemoryAddressExclusive(-1);

        for (
                int address = cell.getLowAllocatedDaughterMemoryAddressInclusive();
                address < cell.getHighAllocatedDaughterMemoryAddressExclusive();
                address++
        ) {
            allocatedAddresses.remove(address);
        }
        cell.setLowAllocatedDaughterMemoryAddressInclusive(-1);
        cell.setHighAllocatedDaughterMemoryAddressExclusive(-1);
    }
}
