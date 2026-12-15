package entities.instructions;

import entities.enums.InstructionCode;

public class Read implements Instruction {
    static final int instructionCode = InstructionCode.READ.getCode();

    public Read() {}

    @Override
    public String toString() {
        return "(A=" + instructionCode + ")";
    }
}
