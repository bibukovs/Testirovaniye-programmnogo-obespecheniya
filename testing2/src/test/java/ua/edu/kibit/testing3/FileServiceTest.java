package ua.edu.kibit.testing3;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.MockedStatic;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mockStatic;

public class FileServiceTest {

    @Test
    void readFile() throws IOException {
        try (MockedStatic<Files> mockedFiles = mockStatic(Files.class)) {
            mockedFiles.when(() -> Files.readAllBytes(any(Path.class)))
                    .thenReturn("content".getBytes());
            FileService fileService = new FileService();

            assertEquals("content", fileService.readFile("test-data.csv"));
        }
    }

    @Test
    void writeFile() throws IOException {
        try (MockedStatic<Files> mockedFiles = mockStatic(Files.class)) {
            mockedFiles.when(() -> Files.write(any(Path.class), any(byte[].class)))
                    .thenReturn(null);
            FileService fileService = new FileService();

            assertDoesNotThrow(() -> fileService.writeFile("out.txt", "content"));

            mockedFiles.verify(() -> Files.write(any(Path.class), any(byte[].class)));
        }
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void fileExists_whenFileNameIsInvalid_thenThrowIllegalArgumentException(String fileName) {
        FileService fileService = new FileService();

        assertThrows(IllegalArgumentException.class, () -> fileService.fileExists(fileName));
    }

    @Test
    void fileExists_whenFileExists_thenReturnTrue() throws IOException {
        try (MockedStatic<Files> mockedFiles = mockStatic(Files.class)) {
            mockedFiles.when(() -> Files.exists(any(Path.class))).thenReturn(true);
            FileService fileService = new FileService();

            assertTrue(fileService.fileExists("test.txt"));
        }
    }

    @Test
    void fileExists_whenFileDoesNotExist_thenReturnFalse() throws IOException {
        try (MockedStatic<Files> mockedFiles = mockStatic(Files.class)) {
            mockedFiles.when(() -> Files.exists(any(Path.class))).thenReturn(false);
            FileService fileService = new FileService();

            assertFalse(fileService.fileExists("test.txt"));
        }
    }
}