package entities.instructions;

import entities.enums.InstructionCode;

public class Push implements Instruction {
    static final int instructionCode = InstructionCode.PUSH.getCode();
    private int value;

    public Push(int value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "(A=" + instructionCode + ", B=" + value + ")";
    }
}
