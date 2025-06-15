package eapli.shodrone.showproposal.application;

import java.io.File;

/**
 * Service interface for handling file storage operations.
 */
public interface FileStorageService {

    /**
     * Stores a file in the specified directory.
     *
     * @param file      the file to store
     * @param directory the target directory
     * @return the path where the file was stored
     * @throws IllegalArgumentException if file is null or invalid
     * @throws RuntimeException         if storage operation fails
     */
    String storeFile(File file, String directory);

    /**
     * Deletes a file from storage.
     *
     * @param filePath the path of the file to delete
     * @throws RuntimeException if deletion fails
     */
    void deleteFile(String filePath);

    /**
     * Checks if a file exists in storage.
     *
     * @param filePath the path of the file to check
     * @return true if file exists, false otherwise
     */
    boolean fileExists(String filePath);
}
