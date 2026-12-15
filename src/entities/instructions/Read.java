package entities.instructions;

import entities.enums.InstructionCode;

public class Read implements Instruction {
    private static final int instructionCode = InstructionCode.READ.getCode();
    private byte[] bytes;

    public Read() {
        bytes = new byte[5];
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) (((long) instructionCode >>> (i * 8)) & 0xFF);
        }
    }

    @Override
    public String toString() {
        return "(A=" + instructionCode + ")";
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
