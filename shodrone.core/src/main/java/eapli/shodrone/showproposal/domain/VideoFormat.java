package eapli.shodrone.showproposal.domain;

public enum VideoFormat {
    MP4("mp4", "video/mp4"),
    AVI("avi", "video/x-msvideo"),
    MOV("mov", "video/quicktime");

    private final String extension;
    private final String mimeType;

    VideoFormat(String extension, String mimeType) {
        this.extension = extension;
        this.mimeType = mimeType;
    }

    public String getExtension() {
        return extension;
    }

    public String getMimeType() {
        return mimeType;
    }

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