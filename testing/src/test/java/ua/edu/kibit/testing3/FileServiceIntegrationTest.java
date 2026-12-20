package ua.edu.kibit.testing3;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class FileServiceIntegrationTest {

    @TempDir
    Path tempDir;

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void fileExists_whenFileNameIsInvalid_thenThrowIllegalArgumentException(String fileName) {
        // Arrange
        FileService fileService = new FileService();

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> fileService.fileExists(fileName));
    }

    @Test
    void fileExists_whenFileExists_thenReturnTrue() throws IOException {
        // Arrange
        FileService fileService = new FileService();
        Path file = tempDir.resolve("test.txt");
        Files.writeString(file, "content");

        // Act
        boolean result = fileService.fileExists(file.toString());

        // Assert
        assertTrue(result);
    }

    @Test
    void fileExists_whenFileDoesNotExist_thenReturnFalse() throws IOException {
        // Arrange
        FileService fileService = new FileService();
        Path file = tempDir.resolve("missing.txt");

        // Act
        boolean result = fileService.fileExists(file.toString());

        // Assert
        assertFalse(result);
    }
}