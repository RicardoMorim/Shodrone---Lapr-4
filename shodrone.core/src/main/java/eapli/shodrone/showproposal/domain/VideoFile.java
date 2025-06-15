package eapli.shodrone.showproposal.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Lob;
import jakarta.persistence.Column;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * The type Video file.
 */
@Embeddable
@EqualsAndHashCode
@Getter
public class VideoFile implements ValueObject {

    private static final long serialVersionUID = 1L;

    // File metadata
    @Column(name = "video_filename", nullable = false)
    private String fileName;

    @Column(name = "video_file_path")
    private String filePath; // Keep for backward compatibility

    @Column(name = "video_file_format", nullable = false)
    private VideoFormat fileFormat;

    @Column(name = "video_file_size", nullable = false)
    private Long fileSize;

    @Column(name = "video_upload_timestamp", nullable = false)
    private LocalDateTime uploadTimestamp;

    // NEW: Store actual video content in database
    @Lob
    @Column(name = "video_content", nullable = false)
    private byte[] videoContent;

    @Column(name = "video_mime_type")
    private String mimeType;

    /**
     * Instantiates a new Video file.
     */
    protected VideoFile() {
        // for ORM
    }

    /**
     * Creates a VideoFile with content stored in database.
     *
     * @param fileName     the file name
     * @param filePath     the file path
     * @param fileFormat   the file format
     * @param fileSize     the file size
     * @param videoContent the video content
     */
    public VideoFile(String fileName, String filePath, VideoFormat fileFormat,
                     Long fileSize, byte[] videoContent) {
        Preconditions.noneNull(fileName, fileFormat, fileSize, videoContent);
        Preconditions.ensure(!fileName.trim().isEmpty(), "File name cannot be empty");
        Preconditions.ensure(fileSize > 0, "File size must be positive");
        Preconditions.ensure(videoContent.length > 0, "Video content cannot be empty");

        this.fileName = fileName.trim();
        this.filePath = filePath;
        this.fileFormat = fileFormat;
        this.fileSize = fileSize;
        this.videoContent = videoContent.clone(); // Defensive copy
        this.uploadTimestamp = LocalDateTime.now();
        this.mimeType = fileFormat.getMimeType();
    }

    /**
     * Factory method to create VideoFile from file.
     *
     * @param fileName the file name
     * @param filePath the file path
     * @param fileSize the file size
     * @param content  the content
     * @return the video file
     */
    public static VideoFile valueOf(String fileName, String filePath, Long fileSize, byte[] content) {
        VideoFormat format = VideoFormat.fromFileName(fileName);
        return new VideoFile(fileName, filePath, format, fileSize, content);
    }

    /**
     * Gets the file size in MB.
     *
     * @return the file size mb
     */
    public double getFileSizeMB() {
        return fileSize / (1024.0 * 1024.0);
    }

    /**
     * Gets a copy of the video content.
     *
     * @return the byte [ ]
     */
    public byte[] getVideoContent() {
        return videoContent != null ? videoContent.clone() : new byte[0];
    }

    /**
     * Generates a serving URL for this video.
     *
     * @param proposalId the proposal id
     * @return the serving url
     */
    public String getServingUrl(Long proposalId) {
        return String.format("http://localhost:8080/api/proposals/%d/video", proposalId);
    }
}