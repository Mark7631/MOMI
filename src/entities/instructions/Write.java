package entities.instructions;

import entities.enums.InstructionCode;

public class Write implements Instruction {
    private static final int instructionCode = InstructionCode.WRITE.getCode();
    private int value;
    private byte[] bytes;

    public Write(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Значения команд не могут быть отрицательными");
        }
        this.value = value;
        long toBinary = ((long) value << 4) | instructionCode;
        bytes = new byte[5];
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) ((toBinary >>> (i * 8)) & 0xFF);
        }
    }

    @Override
    public String toString() {
        return "(A=" + instructionCode + ", B=" + value + ")";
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
