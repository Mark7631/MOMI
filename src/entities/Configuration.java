package entities;

import java.nio.file.Path;

public record Configuration(
        Path input,
        Path output,
        boolean isTest
) {}
