package entities.instructions;

import entities.enums.InstructionCode;

public class Abs implements Instruction {
    private static final int instructionCode = InstructionCode.ABS.getCode();
    private int toValue;
    private int fromValue;
    private byte[] bytes;

    public Abs(int toValue, int fromValue) {
        if (toValue < 0 || fromValue < 0) {
            throw new IllegalArgumentException("Значения команд не могут быть отрицательными");
        }
        this.toValue = toValue;
        this.fromValue = fromValue;
        long toBinary = ((long) fromValue << 20) | ((long) toValue << 4) | instructionCode;
        bytes = new byte[5];
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) ((toBinary >>> (i * 8)) & 0xFF);
        }
    }

    @Override
    public String toString() {
        return "(A=" + instructionCode + ", B=" + toValue + ", C=" + fromValue + ")";
    }

    @Override
    public byte[] getBytes() {
        return bytes;
    }

    @Override
    public String getPrintableBytes() {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < bytes.length; i++) {
            if (i > 0) {
                out.append(", ");
            }
            out.append(String.format("0x%02X", bytes[i] & 0xFF));
        }
        return out.toString();
    }
}
