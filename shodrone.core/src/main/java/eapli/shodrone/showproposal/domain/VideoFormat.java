package eapli.shodrone.showproposal.domain;

import java.util.Arrays;

/**
 * Enumeration representing supported video formats for simulation videos.
 */
public enum VideoFormat {
    MP4("mp4"),
    AVI("avi"), 
    MOV("mov");

    private final String extension;

    VideoFormat(String extension) {
        this.extension = extension;
    }

    public String getExtension() {
        return extension;
    }

    /**
     * Checks if the given file extension is supported.
     *
     * @param extension the file extension to check
     * @return true if the format is supported, false otherwise
     */
    public static boolean isSupported(String extension) {
        if (extension == null || extension.trim().isEmpty()) {
            return false;
        }
        String cleanExtension = extension.toLowerCase().replace(".", "");
        return Arrays.stream(values())
                .anyMatch(format -> format.extension.equals(cleanExtension));
    }

    /**
     * Gets the VideoFormat from a file extension.
     *
     * @param extension the file extension
     * @return the corresponding VideoFormat
     * @throws IllegalArgumentException if the extension is not supported
     */
    public static VideoFormat fromExtension(String extension) {
        if (extension == null || extension.trim().isEmpty()) {
            throw new IllegalArgumentException("Extension cannot be null or empty");
        }
        
        String cleanExtension = extension.toLowerCase().replace(".", "");
        return Arrays.stream(values())
                .filter(format -> format.extension.equals(cleanExtension))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unsupported video format: " + extension));
    }
}
