package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class Cell {
    private Cell parent;
    private Date birthDate;
    private Date deathDate;
    private CPU cpu;
    private int lowAllocatedMotherMemoryAddressInclusive;
    private int highAllocatedMotherMemoryAddressExclusive;
    private int lowAllocatedDaughterMemoryAddressInclusive;
    private int highAllocatedDaughterMemoryAddressExclusive;
    //private int[] instructions;

    public Cell() {
        lowAllocatedMotherMemoryAddressInclusive = -1;
        highAllocatedMotherMemoryAddressExclusive = -1;
        lowAllocatedDaughterMemoryAddressInclusive = -1;
        highAllocatedDaughterMemoryAddressExclusive = -1;
    }

    public Cell(Date birthDate) {
        this.birthDate = birthDate;
        lowAllocatedMotherMemoryAddressInclusive = -1;
        highAllocatedMotherMemoryAddressExclusive = -1;
        lowAllocatedDaughterMemoryAddressInclusive = -1;
        highAllocatedDaughterMemoryAddressExclusive = -1;
    }
}
