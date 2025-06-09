package eapli.shodrone.showproposal.application;

import eapli.framework.validations.Preconditions;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * Implementation of FileStorageService for handling video file storage.
 */
@Service
public class FileStorageServiceImpl implements FileStorageService {

    private static final String STORAGE_BASE_PATH = System.getProperty("user.home") + "/shodrone/videos";
    private static final DateTimeFormatter TIMESTAMP_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    @Override
    public String storeFile(File file, String directory) {
        Preconditions.noneNull(file, "File cannot be null");
        Preconditions.nonEmpty(directory, "Directory cannot be null or empty");
        
        if (!file.exists()) {
            throw new IllegalArgumentException("File does not exist: " + file.getAbsolutePath());
        }
        
        if (!file.isFile()) {
            throw new IllegalArgumentException("Path is not a file: " + file.getAbsolutePath());
        }

        try {
            ensureStorageDirectory(directory);
            String uniqueFileName = generateUniqueFileName(file.getName());
            Path targetPath = Paths.get(STORAGE_BASE_PATH, directory, uniqueFileName);
            
            Files.copy(file.toPath(), targetPath, StandardCopyOption.REPLACE_EXISTING);
            
            return targetPath.toString();
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file: " + file.getName(), e);
        }
    }

    @Override
    public void deleteFile(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            return; // Nothing to delete
        }

        try {
            Path path = Paths.get(filePath);
            if (Files.exists(path)) {
                Files.delete(path);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete file: " + filePath, e);
        }
    }

    @Override
    public boolean fileExists(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            return false;
        }
        
        Path path = Paths.get(filePath);
        return Files.exists(path) && Files.isRegularFile(path);
    }

    /**
     * Ensures the storage directory exists.
     *
     * @param directory the directory name
     * @throws IOException if directory creation fails
     */
    private void ensureStorageDirectory(String directory) throws IOException {
        Path dirPath = Paths.get(STORAGE_BASE_PATH, directory);
        if (!Files.exists(dirPath)) {
            Files.createDirectories(dirPath);
        }
    }

    /**
     * Generates a unique filename with timestamp and UUID.
     *
     * @param originalFileName the original file name
     * @return a unique file name
     */
    private String generateUniqueFileName(String originalFileName) {
        String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMATTER);
        String uuid = UUID.randomUUID().toString().substring(0, 8);
        String extension = getFileExtension(originalFileName);
        
        return String.format("%s_%s_%s.%s", 
                getFileNameWithoutExtension(originalFileName), 
                timestamp, 
                uuid, 
                extension);
    }

    /**
     * Gets the file extension from a filename.
     *
     * @param fileName the file name
     * @return the file extension
     */
    private String getFileExtension(String fileName) {
        int lastDotIndex = fileName.lastIndexOf('.');
        return lastDotIndex > 0 ? fileName.substring(lastDotIndex + 1) : "";
    }

    /**
     * Gets the filename without extension.
     *
     * @param fileName the file name
     * @return the filename without extension
     */
    private String getFileNameWithoutExtension(String fileName) {
        int lastDotIndex = fileName.lastIndexOf('.');
        return lastDotIndex > 0 ? fileName.substring(0, lastDotIndex) : fileName;
    }
}
