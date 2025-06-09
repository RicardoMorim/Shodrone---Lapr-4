package eapli.shodrone.showproposal.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Value object representing a video file associated with a show proposal.
 */
@Getter
@Embeddable
public class VideoFile implements ValueObject {

    private static final long serialVersionUID = 1L;
    private static final long MAX_FILE_SIZE_MB = 500; // 500MB limit
    private static final long MAX_FILE_SIZE_BYTES = MAX_FILE_SIZE_MB * 1024 * 1024;

    @Column(name = "video_file_name")
    private String fileName;

    @Column(name = "video_file_path")
    private String filePath;

    @Enumerated(EnumType.STRING)
    @Column(name = "video_file_format")
    private VideoFormat fileFormat;

    @Column(name = "video_file_size")
    private Long fileSize;

    @Column(name = "video_upload_timestamp")
    private LocalDateTime uploadTimestamp;

    /**
     * Default constructor for ORM.
     */
    protected VideoFile() {
        // for ORM
    }

    /**
     * Creates a new VideoFile.
     *
     * @param fileName   the original file name
     * @param filePath   the stored file path
     * @param fileFormat the video format
     * @param fileSize   the file size in bytes
     */
    public VideoFile(String fileName, String filePath, VideoFormat fileFormat, Long fileSize) {
        Preconditions.nonEmpty(fileName, "File name cannot be null or empty");
        Preconditions.nonEmpty(filePath, "File path cannot be null or empty");
        Preconditions.noneNull(fileFormat, "File format cannot be null");
        Preconditions.noneNull(fileSize, "File size cannot be null");

        validateFileFormat(fileName);
        validateFileSize(fileSize);

        this.fileName = fileName;
        this.filePath = filePath;
        this.fileFormat = fileFormat;
        this.fileSize = fileSize;
        this.uploadTimestamp = LocalDateTime.now();
    }

    /**
     * Creates a VideoFile from file information.
     *
     * @param fileName the file name
     * @param filePath the file path
     * @param fileSize the file size in bytes
     * @return a new VideoFile instance
     */
    public static VideoFile valueOf(String fileName, String filePath, Long fileSize) {
        String extension = extractFileExtension(fileName);
        VideoFormat format = VideoFormat.fromExtension(extension);
        return new VideoFile(fileName, filePath, format, fileSize);
    }

    /**
     * Validates if the file format is supported.
     *
     * @return true if format is valid
     */
    public boolean isValidFormat() {
        return fileFormat != null && VideoFormat.isSupported(fileFormat.getExtension());
    }

    /**
     * Validates if the file size is within limits.
     *
     * @return true if size is valid
     */
    public boolean isValidSize() {
        return fileSize != null && fileSize > 0 && fileSize <= MAX_FILE_SIZE_BYTES;
    }

    /**
     * Validates the file format from filename.
     *
     * @param fileName the file name
     * @throws IllegalArgumentException if format is not supported
     */
    private void validateFileFormat(String fileName) {
        String extension = extractFileExtension(fileName);
        if (!VideoFormat.isSupported(extension)) {
            throw new IllegalArgumentException("Unsupported video format: " + extension + 
                ". Supported formats: MP4, AVI, MOV");
        }
    }

    /**
     * Validates the file size.
     *
     * @param size the file size in bytes
     * @throws IllegalArgumentException if size is invalid
     */
    private void validateFileSize(Long size) {
        if (size <= 0) {
            throw new IllegalArgumentException("File size must be positive");
        }
        if (size > MAX_FILE_SIZE_BYTES) {
            throw new IllegalArgumentException("File size exceeds maximum limit of " + MAX_FILE_SIZE_MB + "MB");
        }
    }

    /**
     * Extracts file extension from filename.
     *
     * @param fileName the file name
     * @return the file extension
     */
    private static String extractFileExtension(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("File name cannot be null or empty");
        }
        
        int lastDotIndex = fileName.lastIndexOf('.');
        if (lastDotIndex == -1 || lastDotIndex == fileName.length() - 1) {
            throw new IllegalArgumentException("File name must have a valid extension");
        }
        
        return fileName.substring(lastDotIndex + 1);
    }

    /**
     * Gets the file size in megabytes.
     *
     * @return file size in MB
     */
    public double getFileSizeMB() {
        return fileSize / (1024.0 * 1024.0);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        VideoFile videoFile = (VideoFile) o;
        return Objects.equals(fileName, videoFile.fileName) &&
                Objects.equals(filePath, videoFile.filePath) &&
                fileFormat == videoFile.fileFormat &&
                Objects.equals(fileSize, videoFile.fileSize);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fileName, filePath, fileFormat, fileSize);
    }

    @Override
    public String toString() {
        return String.format("VideoFile{fileName='%s', format=%s, size=%.2fMB}", 
                fileName, fileFormat, getFileSizeMB());
    }
}
