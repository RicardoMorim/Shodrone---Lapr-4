package eapli.shodrone.showproposal.domain;

/**
 * The enum Video format.
 */
public enum VideoFormat {
    /**
     * Mp 4 video format.
     */
    MP4("mp4", "video/mp4"),
    /**
     * Avi video format.
     */
    AVI("avi", "video/x-msvideo"),
    /**
     * Mov video format.
     */
    MOV("mov", "video/quicktime");

    private final String extension;
    private final String mimeType;

    VideoFormat(String extension, String mimeType) {
        this.extension = extension;
        this.mimeType = mimeType;
    }

    /**
     * Gets extension.
     *
     * @return the extension
     */
    public String getExtension() {
        return extension;
    }

    /**
     * Gets mime type.
     *
     * @return the mime type
     */
    public String getMimeType() {
        return mimeType;
    }

    /**
     * From file name video format.
     *
     * @param fileName the file name
     * @return the video format
     */
    public static VideoFormat fromFileName(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("File name cannot be null or empty");
        }

        String lowerFileName = fileName.toLowerCase();
        for (VideoFormat format : values()) {
            if (lowerFileName.endsWith("." + format.extension)) {
                return format;
            }
        }

        throw new IllegalArgumentException("Unsupported video format for file: " + fileName);
    }

    /**
     * Is supported boolean.
     *
     * @param fileExtension the file extension
     * @return the boolean
     */
    public static boolean isSupported(String fileExtension) {
        if (fileExtension == null || fileExtension.trim().isEmpty()) {
            throw new IllegalArgumentException("File extension cannot be null or empty");
        }

        String lowerFileExtension = fileExtension.toLowerCase();
        for (VideoFormat format : values()) {
            if (lowerFileExtension.contains(format.extension)) {
                return true;
            }
        }

        return false;
    }

    /**
     * From extension video format.
     *
     * @param fileExtension the file extension
     * @return the video format
     */
    public static VideoFormat fromExtension(String fileExtension) {
        if (fileExtension == null || fileExtension.trim().isEmpty()) {
            throw new IllegalArgumentException("File extension cannot be null or empty");
        }

        String lowerFileExtension = fileExtension.toLowerCase();
        for (VideoFormat format : values()) {
            if (lowerFileExtension.contains(format.extension)) {
                return format;
            }
        }
        return null;
    }
}