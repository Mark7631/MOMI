package services;

import entities.instructions.*;

import java.util.ArrayList;
import java.util.List;

public class InstructionListService {

    public static List<Instruction> getListInstruction(List<String> rawInstructions) throws IllegalArgumentException {
        List<Instruction> instructions = new ArrayList<>();
        for (int i = 0; i < rawInstructions.size(); i++) {
            String line = rawInstructions.get(i).trim();
            if (line.isBlank()) {
                continue;
            }

            if (line.startsWith("push(")) {
                instructions.add(parsePush(line, 5));
            } else if (line.equals("read(pop())")) {
                instructions.add(new Read());
            } else if (line.startsWith("write(pop() + ")) {
                instructions.add(parseWrite(line, 14));
            } else if (line.startsWith("abs(")) {
                instructions.add(parseAbs(line, 4));
            } else {
                throw new IllegalArgumentException("Строка начинается с неизвестного синтаксиса: " + line);
            }
        }
        return instructions;
    }

    private static Instruction parsePush(String line, int offset) throws IllegalArgumentException {
        if (line.indexOf(")") != line.length() - 1) {
            throw new IllegalArgumentException("Найдена скобка ), не стоящая в конце: " + line);
        }

        String substring = line.substring(offset, line.length() - 1);
        try {
            int value = Integer.parseInt(substring);
            return new Push(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Не удалось получить число из части строки(" +
                    substring + ") в строке: " + line);
        }
    }

    private static Instruction parseWrite(String line, int offset) throws IllegalArgumentException {
        if (line.indexOf(")", offset) != line.length() - 1) {
            throw new IllegalArgumentException("Найдена скобка ), стоящая после \"write(pop() + \" " +
                    "и не стоящая в конце: " + line);
        }

        String substring = line.substring(offset, line.length() - 1);
        try {
            int value = Integer.parseInt(substring);
            return new Write(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Не удалось получить число из части строки(" +
                    substring + ") в строке: " + line);
        }
    }

    private static Instruction parseAbs(String line, int offset) throws IllegalArgumentException {
        if (line.indexOf(")", offset) != line.length() - 1) {
            throw new IllegalArgumentException("Найдена скобка ), не стоящая в конце: " + line);
        }

        String substring = line.substring(offset, line.length() - 1);
        String[] values = substring.split(", ");
        int toValue = -1;
        int fromValue = -1;
        try {
            toValue = Integer.parseInt(values[0]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Не удалось получить число из части строки(" +
                    values[0] + ") в строке: " + line);
        }
        try {
            fromValue = Integer.parseInt(values[1]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Не удалось получить число из части строки(" +
                    values[1] + ") в строке: " + line);
        }
        return new Abs(toValue, fromValue);
    }
}
