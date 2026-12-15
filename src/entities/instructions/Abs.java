package entities.instructions;

import entities.enums.InstructionCode;

public class Abs implements Instruction {
    static final int instructionCode = InstructionCode.ABS.getCode();
    private int toValue;
    private int fromValue;

    public Abs(int toValue, int fromValue) {
        this.toValue = toValue;
        this.fromValue = fromValue;
    }

    @Override
    public String toString() {
        return "(A=" + instructionCode + ", B=" + toValue + ", C=" + fromValue + ")";
    }
}
