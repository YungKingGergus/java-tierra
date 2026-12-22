package org.example;

public class InstructionMapper {
    public static String mapCodeToInstruction(long code) {
        if (code == 0) {
            return "noOperationZero";
        }
        if (code == 1) {
            return "noOperationOne";
        }
        if (code == 2) {
            return "flipLowOrderBitOfCx";
        }
        if (code == 3) {
            return "shiftCxLeft";
        }
        if (code == 4) {
            return "zeroCx";
        }
        if (code == 5) {
            return "execNextInstrIfCxEqualsZero";
        }
        if (code == 6) {
            return "subBxFromAxStoreInCx";
        }
        if (code == 7) {
            return "subCxFromAxStoreInAx";
        }
        if (code == 8) {
            return "incAx";
        }
        if (code == 9) {
            return "incBx";
        }
        if (code == 10) {
            return "incCx";
        }
        if (code == 11) {
            return "decCx";
        }
        if (code == 12) {
            return "pushAxOntoStack";
        }
        if (code == 13) {
            return "pushBxOntoStack";
        }
        if (code == 14) {
            return "pushCxOntoStack";
        }
        if (code == 15) {
            return "pushDxOntoStack";
        }
        if (code == 16) {
            return "popStackIntoAx";
        }
        if (code == 17) {
            return "popStackIntoBx";
        }
        if (code == 18) {
            return "popStackIntoCx";
        }
        if (code == 19) {
            return "popStackIntoDx";
        }
        if (code == 20) {
            return "jumpToTemplate";
        }
        if (code == 21) {
            return "jumpBackwardToTemplate";
        }
        if (code == 22) {
            return "callProcedure";
        }
        if (code == 23) {
            return "returnFromProcedure";
        }
        if (code == 24) {
            return "moveCxToDx";
        }
        if (code == 25) {
            return "moveAxToBx";
        }
        if (code == 26) {
            return "moveInstrAtAddressInBxToAddressInAx";
        }
        if (code == 27) {
            return "addressOfNearestComplementTemplateToAx";
        }
        if (code == 28) {
            return "addressBackwardOfNearestComplementTemplateToAx";
        }
        if (code == 29) {
            return "addressForwardOfNearestComplementTemplateToAx";
        }
        if (code == 30) {
            return "allocateDaughterMemoryBlockOfSizeSpecifiedByCx";
        }
        if (code == 31) {
            return "divide";
        }

        return "instructionNotRecognized";
    }
}
