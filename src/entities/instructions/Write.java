package entities.instructions;

import entities.enums.InstructionCode;

public class Write implements Instruction {
    static final int instructionCode = InstructionCode.WRITE.getCode();
    private int value;

    public Write(int value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "(A=" + instructionCode + ", B=" + value + ")";
    }
}
