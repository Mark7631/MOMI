import entities.Configuration;
import entities.instructions.Instruction;
import services.ArgumentService;
import services.InstructionListService;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

class Main {
    public static void main(String[] args) {
        Configuration configuration = ArgumentService.handle(args);
        try {
            List<String> lines = Files.readAllLines(configuration.input(), StandardCharsets.UTF_8);
            List<Instruction> instructions = InstructionListService.getListInstruction(lines);
            if (configuration.isTest()) {
                printInstructions(instructions);
            }
            writeInstructions(instructions, configuration.output());
            System.out.println("Было записано " + (instructions.size() * 5) + " байт");
        } catch (IOException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void printInstructions(List<Instruction> instructions) {
        System.out.println("Список инструкций:");
        for (int i = 0; i < instructions.size(); i++) {
            System.out.println("Команда №" + (i + 1) + " " + instructions.get(i).getPrintableBytes());
        }
        System.out.println("Конец списка");
    }

    private static void writeInstructions(List<Instruction> instructions, Path path) throws IOException {
        try (OutputStream out = new BufferedOutputStream(Files.newOutputStream(path))) {
            for (int i = 0; i < instructions.size(); i++) {
                out.write(instructions.get(i).getBytes());
            }
        } catch (IOException e) {
            System.out.println("Не удалось записать в файл машинное представление");
        }
    }
}
