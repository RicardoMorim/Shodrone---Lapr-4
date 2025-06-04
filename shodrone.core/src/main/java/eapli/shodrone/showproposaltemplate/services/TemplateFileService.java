package eapli.shodrone.showproposaltemplate.services;

import eapli.framework.domain.services.DomainService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Domain service for handling template file operations.
 * Provides utilities for reading template files and managing template content.
 */
@DomainService
public class TemplateFileService {

    private static final Logger LOGGER = LoggerFactory.getLogger(TemplateFileService.class);

    // Template directories in order of priority
    private static final String[] TEMPLATE_DIRECTORIES = {
            "plugin.antlr/src/main/resources/show_proposals/",
            "templates/",
            "resources/templates/",
            "src/main/resources/templates/"
    };

    /**
     * Reads content from a template file.
     * First tries the exact path, then searches in default directories.
     *
     * @param filePath The path to the template file or just filename
     * @return The file content with proper line endings
     * @throws IOException if the file cannot be read
     * @throws IllegalArgumentException if the file path is invalid
     */
    public String readTemplateFile(String filePath) throws IOException {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("File path cannot be null or empty");
        }

        String trimmedPath = filePath.trim();
        Path actualPath = null;

        LOGGER.debug("Attempting to read template file: {}", trimmedPath);

        // First, try the exact path
        Path directPath = Paths.get(trimmedPath);
        if (Files.exists(directPath) && Files.isRegularFile(directPath)) {
            actualPath = directPath;
            LOGGER.debug("Found file at direct path: {}", directPath.toAbsolutePath());
        } else {
            // If direct path doesn't work, search in default directories
            actualPath = findFileInDefaultDirectories(trimmedPath);
        }

        if (actualPath == null) {
            // Generate helpful error message with suggestions
            List<String> suggestions = suggestTemplateFiles(trimmedPath);
            String suggestionText = suggestions.isEmpty() ?
                    "No similar files found." :
                    "Did you mean: " + String.join(", ", suggestions);

            throw new IOException("File not found: " + trimmedPath + ". " + suggestionText);
        }

        if (!Files.isReadable(actualPath)) {
            throw new IOException("File is not readable: " + actualPath.toAbsolutePath());
        }

        String content = Files.readString(actualPath);

        // Ensure content ends with newline for ANTLR compatibility
        if (!content.endsWith("\n")) {
            content = content + "\n";
        }

        LOGGER.info("Successfully read template file: {} ({} characters)",
                actualPath.getFileName(), content.length());

        return content;
    }

    /**
     * Searches for a file in the default template directories.
     *
     * @param fileName The file name to search for
     * @return Path to the file if found, null otherwise
     */
    private Path findFileInDefaultDirectories(String fileName) {
        for (String directory : TEMPLATE_DIRECTORIES) {
            Path dirPath = Paths.get(directory);
            if (!Files.exists(dirPath) || !Files.isDirectory(dirPath)) {
                continue;
            }

            // Check if file exists directly in this directory
            Path filePath = dirPath.resolve(fileName);
            if (Files.exists(filePath) && Files.isRegularFile(filePath)) {
                LOGGER.debug("Found file in default directory: {}", filePath.toAbsolutePath());
                return filePath;
            }

            // If fileName contains subdirectories, try that too
            if (fileName.contains("/") || fileName.contains("\\")) {
                Path subPath = Paths.get(directory, fileName);
                if (Files.exists(subPath) && Files.isRegularFile(subPath)) {
                    LOGGER.debug("Found file at subdirectory path: {}", subPath.toAbsolutePath());
                    return subPath;
                }
            }
        }

        LOGGER.debug("File '{}' not found in any default directory", fileName);
        return null;
    }

    /**
     * Lists available template files in default directories.
     * Uses LinkedHashSet to maintain order and avoid duplicates.
     *
     * @return List of available template file paths
     */
    public List<String> listAvailableTemplates() {
        Set<String> uniqueFiles = new LinkedHashSet<>();

        for (String directory : TEMPLATE_DIRECTORIES) {
            Path dirPath = Paths.get(directory);
            if (!Files.exists(dirPath) || !Files.isDirectory(dirPath)) {
                continue;
            }

            try (Stream<Path> files = Files.list(dirPath)) {
                files.filter(Files::isRegularFile)
                        .filter(this::isTemplateFileExtension)
                        .map(path -> directory + path.getFileName().toString())
                        .forEach(uniqueFiles::add);
            } catch (IOException e) {
                LOGGER.debug("Failed to list files in directory: {}", directory, e);
            }
        }

        return new ArrayList<>(uniqueFiles);
    }

    /**
     * Validates that a file path points to a readable template file.
     *
     * @param filePath The file path to validate
     * @return true if the file is valid and readable
     */
    public boolean isValidTemplateFile(String filePath) {
        try {
            String trimmedPath = filePath.trim();

            // Try direct path first
            Path directPath = Paths.get(trimmedPath);
            if (Files.exists(directPath) && Files.isRegularFile(directPath) &&
                    Files.isReadable(directPath) && isTemplateFileExtension(directPath)) {
                return true;
            }

            // Try finding in default directories
            Path foundPath = findFileInDefaultDirectories(trimmedPath);
            return foundPath != null && Files.isReadable(foundPath) &&
                    isTemplateFileExtension(foundPath);

        } catch (Exception e) {
            LOGGER.debug("File validation failed for path: {}", filePath, e);
            return false;
        }
    }

    /**
     * Suggests alternative file paths if the provided path is not found.
     *
     * @param searchTerm The file name or term to search for
     * @return List of suggested file paths
     */
    public List<String> suggestTemplateFiles(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return List.of();
        }

        String lowerSearchTerm = searchTerm.toLowerCase().trim();
        Set<String> suggestions = new LinkedHashSet<>();

        for (String directory : TEMPLATE_DIRECTORIES) {
            Path dirPath = Paths.get(directory);
            if (!Files.exists(dirPath) || !Files.isDirectory(dirPath)) {
                continue;
            }

            try (Stream<Path> files = Files.list(dirPath)) {
                files.filter(Files::isRegularFile)
                        .filter(this::isTemplateFileExtension)
                        .map(Path::getFileName)
                        .map(Path::toString)
                        .filter(fileName -> fileName.toLowerCase().contains(lowerSearchTerm) ||
                                lowerSearchTerm.contains(fileName.toLowerCase().replaceAll("\\.[^.]+$", "")))
                        .forEach(suggestions::add);
            } catch (IOException e) {
                LOGGER.debug("Failed to list files for suggestions in directory: {}", directory, e);
            }
        }

        return new ArrayList<>(suggestions);
    }

    /**
     * Lists just the filenames from default directories for user-friendly display.
     *
     * @return List of filenames
     */
    public List<String> listAvailableTemplateFilenames() {
        Set<String> uniqueFilenames = new LinkedHashSet<>();

        for (String directory : TEMPLATE_DIRECTORIES) {
            Path dirPath = Paths.get(directory);
            if (!Files.exists(dirPath) || !Files.isDirectory(dirPath)) {
                continue;
            }

            try (Stream<Path> files = Files.list(dirPath)) {
                files.filter(Files::isRegularFile)
                        .filter(this::isTemplateFileExtension)
                        .map(Path::getFileName)
                        .map(Path::toString)
                        .forEach(uniqueFilenames::add);
            } catch (IOException e) {
                LOGGER.debug("Failed to list filenames in directory: {}", directory, e);
            }
        }

        return new ArrayList<>(uniqueFilenames);
    }

    private boolean isTemplateFileExtension(Path path) {
        String fileName = path.getFileName().toString().toLowerCase();
        return fileName.endsWith(".txt") ||
                fileName.endsWith(".template") ||
                fileName.endsWith(".tmpl");
    }
}