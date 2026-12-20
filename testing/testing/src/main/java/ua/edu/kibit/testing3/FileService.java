package ua.edu.kibit.testing3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileService {

    public String readFile(String fileName) throws IOException {
        Path path = Paths.get(fileName);
        return new String(Files.readAllBytes(path));
    }

    public void writeFile(String fileName, String content) throws IOException {
        Path path = Paths.get(fileName);
        Files.write(path, content.getBytes());
    }

    public boolean fileExists(String fileName) throws IOException {
        if (fileName == null || fileName.isBlank()) {
            throw new IllegalArgumentException("File name cannot be empty");
        }
        Path path = Paths.get(fileName);
        return Files.exists(path);
    }
}