import entities.Configuration;
import entities.instructions.Instruction;
import services.ArgumentService;
import services.InstructionListService;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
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
        } catch (IOException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void printInstructions(List<Instruction> instructions) {
        System.out.println("Список инструкций:");
        for (int i = 0; i < instructions.size(); i++) {
            System.out.println("Команда №" + (i + 1) + " " + instructions.get(i));
        }
        System.out.println("Конец списка");
    }
}
