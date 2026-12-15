package services;

import entities.Configuration;

import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;

public class ArgumentService {
    private final static int MIN_ARGS_LENGTH = 4;
    private final static int MAX_ARGS_LENGTH = 5;
    public static Configuration handle(String[] args) throws IllegalArgumentException {
        if (args.length < MIN_ARGS_LENGTH) {
            throw new IllegalArgumentException("На вход подано меньше 4 параметров");
        } else if (args.length > MAX_ARGS_LENGTH) {
            throw new IllegalArgumentException("Ожидалось только 4-5 параметров, но передано: " + args.length);
        }

        boolean isTest = false;
        Path output = null;
        Path input = null;

        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("--test")) {
                isTest = true;
            } else if (args[i].equals("--input") || args[i].equals("-I")) {
                input = validateReadableFile(args[i + 1]);
                i++;
            } else if (args[i].equals("--output") || args[i].equals("-O")) {
                output = validateWritableFile(args[i + 1]);
                i++;
            } else {
                throw new IllegalArgumentException("Неопознанный параметр: " + args[i]);
            }
        }
        return new Configuration(input, output, isTest);
    }

    public static Path validateReadableFile(String rawPath) {
        Path path = parsePath(rawPath);
        if (!Files.exists(path)) {
            throw new IllegalArgumentException("Входной файл не существует: " + path);
        }
        if (!Files.isRegularFile(path)) {
            throw new IllegalArgumentException("Путь для чтения указывает не на обычный файл: " + path);
        }
        if (!Files.isReadable(path)) {
            throw new IllegalArgumentException("Нет прав на чтение файла: " + path);
        }
        return path;
    }

    public static Path validateWritableFile(String rawPath) throws IllegalArgumentException {
        Path path = parsePath(rawPath);
        if (Files.exists(path)) {
            checkExistingWritableFile(path);
        } else {
            checkParentDirectory(path);
        }
        return path;
    }

    private static Path parsePath(String rawPath) {
        if (rawPath == null || rawPath.isBlank()) {
            throw new IllegalArgumentException("Путь к файлу не задан");
        }
        try {
            return Path.of(rawPath).toAbsolutePath().normalize();
        } catch (InvalidPathException e) {
            throw new IllegalArgumentException("Некорректный синтаксис пути: " + rawPath, e);
        }
    }

    private static void checkExistingWritableFile(Path path) {
        if (!Files.isRegularFile(path)) {
            throw new IllegalArgumentException("Путь для записи указывает не на обычный файл: " + path);
        }
        if (!Files.isWritable(path)) {
            throw new IllegalArgumentException("Нет прав на запись в файл: " + path);
        }
    }

    private static void checkParentDirectory(Path path) {
        Path parent = path.getParent();
        if (parent == null || !Files.isDirectory(parent)) {
            throw new IllegalArgumentException("Родительская директория не существует: " + path);
        }
        if (!Files.isWritable(parent) || !Files.isExecutable(parent)) {
            throw new IllegalArgumentException("Нет прав на создание файла в директории: " + parent);
        }
    }
}
