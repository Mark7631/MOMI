package entities.enums;

public enum InstructionCode {
    PUSH(12), READ(1), WRITE(13), ABS(10);

    private final int code;
    InstructionCode(int code) {
        this.code = code;
    }
    public int getCode() {
        return code;
    }
}
