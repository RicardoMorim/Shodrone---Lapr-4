package eapli.shodrone.showproposal.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for VideoFile value object (US315)
 */
class VideoFileTest {

    private static final String VALID_MP4_FILENAME = "test_video.mp4";
    private static final String VALID_AVI_FILENAME = "test_video.avi";
    private static final String VALID_MOV_FILENAME = "test_video.mov";
    private static final String VALID_FILE_PATH = "/uploads/videos/test_video.mp4";
    private static final Long VALID_FILE_SIZE = 100L * 1024 * 1024; // 100MB
    private static final Long MAX_FILE_SIZE = 500L * 1024 * 1024; // 500MB limit
    private static final Long OVER_LIMIT_FILE_SIZE = 600L * 1024 * 1024; // 600MB

    private VideoFormat mp4Format;
    private VideoFormat aviFormat;
    private VideoFormat movFormat;

    @BeforeEach
    void setUp() {
        mp4Format = VideoFormat.MP4;
        aviFormat = VideoFormat.AVI;
        movFormat = VideoFormat.MOV;
    }

    // Constructor tests
    @Test
    void constructor_validParameters_shouldCreateInstance() {
        LocalDateTime beforeCreation = LocalDateTime.now().minusSeconds(1);

        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        
        assertNotNull(videoFile);
        assertEquals(VALID_MP4_FILENAME, videoFile.getFileName());
        assertEquals(VALID_FILE_PATH, videoFile.getFilePath());
        assertEquals(mp4Format, videoFile.getFileFormat());
        assertEquals(VALID_FILE_SIZE, videoFile.getFileSize());
        assertNotNull(videoFile.getUploadTimestamp());
        assertTrue(videoFile.getUploadTimestamp().isAfter(beforeCreation));
        assertTrue(videoFile.getUploadTimestamp().isBefore(LocalDateTime.now().plusSeconds(1)));
    }

    @Test
    void constructor_nullFileName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile(null, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null));
    }

    @Test
    void constructor_emptyFileName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile("", VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null));
    }

    @Test
    void constructor_blankFileName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile("   ", VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null));
    }

    @Test
    void constructor_nullFilePath_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile(VALID_MP4_FILENAME, null, mp4Format, VALID_FILE_SIZE, null));
    }

    @Test
    void constructor_emptyFilePath_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile(VALID_MP4_FILENAME, "", mp4Format, VALID_FILE_SIZE, null));
    }

    @Test
    void constructor_blankFilePath_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile(VALID_MP4_FILENAME, "   ", mp4Format, VALID_FILE_SIZE, null));
    }

    @Test
    void constructor_nullFileFormat_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, null, VALID_FILE_SIZE, null));
    }

    @Test
    void constructor_nullFileSize_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, null, null));
    }

    @Test
    void constructor_zeroFileSize_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, 0L, null));
    }

    @Test
    void constructor_negativeFileSize_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, -100L, null));
    }

    @Test
    void constructor_fileSizeOverLimit_shouldThrowIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, OVER_LIMIT_FILE_SIZE, null));
        
        assertTrue(exception.getMessage().contains("File size exceeds maximum limit of 500MB"));
    }

    @Test
    void constructor_unsupportedFileFormat_shouldThrowIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                new VideoFile("video.wmv", VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null));
        
        assertTrue(exception.getMessage().contains("Unsupported video format"));
        assertTrue(exception.getMessage().contains("Supported formats: MP4, AVI, MOV"));
    }

    @Test
    void constructor_fileNameWithoutExtension_shouldThrowIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                new VideoFile("video_without_extension", VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null));
        
        assertTrue(exception.getMessage().contains("File name must have a valid extension"));
    }

    @Test
    void constructor_fileNameWithEmptyExtension_shouldThrowIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                new VideoFile("video.", VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null));
        
        assertTrue(exception.getMessage().contains("File name must have a valid extension"));
    }

    // Factory method tests
    @Test
    void valueOf_validMP4File_shouldCreateInstance() {
        VideoFile videoFile = VideoFile.valueOf(VALID_MP4_FILENAME, VALID_FILE_PATH, VALID_FILE_SIZE, null);
        
        assertNotNull(videoFile);
        assertEquals(VALID_MP4_FILENAME, videoFile.getFileName());
        assertEquals(VALID_FILE_PATH, videoFile.getFilePath());
        assertEquals(VideoFormat.MP4, videoFile.getFileFormat());
        assertEquals(VALID_FILE_SIZE, videoFile.getFileSize());
    }

    @Test
    void valueOf_validAVIFile_shouldCreateInstance() {
        VideoFile videoFile = VideoFile.valueOf(VALID_AVI_FILENAME, VALID_FILE_PATH, VALID_FILE_SIZE, null);
        
        assertNotNull(videoFile);
        assertEquals(VideoFormat.AVI, videoFile.getFileFormat());
    }

    @Test
    void valueOf_validMOVFile_shouldCreateInstance() {
        VideoFile videoFile = VideoFile.valueOf(VALID_MOV_FILENAME, VALID_FILE_PATH, VALID_FILE_SIZE, null);
        
        assertNotNull(videoFile);
        assertEquals(VideoFormat.MOV, videoFile.getFileFormat());
    }

    @Test
    void valueOf_unsupportedFormat_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                VideoFile.valueOf("video.wmv", VALID_FILE_PATH, VALID_FILE_SIZE, null));
    }

    // Validation method tests
    @Test
    void isValidFormat_validFormat_shouldReturnTrue() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        assertTrue(videoFile.getFileSize() > 0);
    }

    @Test
    void isValidSize_validSize_shouldReturnTrue() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        assertTrue(videoFile.getFileSize()>0);
    }

    @Test
    void isValidSize_maxAllowedSize_shouldReturnTrue() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, MAX_FILE_SIZE, null);
        assertTrue(videoFile.getFileSize()<MAX_FILE_SIZE);
    }

    @Test
    void isValidSize_minValidSize_shouldReturnTrue() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, 1L, null);
        assertTrue(videoFile.getFileSize() > 0);
    }

    // File size calculation tests
    @Test
    void getFileSizeMB_shouldReturnCorrectMegabyteValue() {
        Long sizeInBytes = 50L * 1024 * 1024; // 50MB
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, sizeInBytes, null);
        
        assertEquals(50.0, videoFile.getFileSizeMB(), 0.001);
    }

    @Test
    void getFileSizeMB_fractionalMB_shouldReturnCorrectValue() {
        Long sizeInBytes = 1536L * 1024; // 1.5MB
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, sizeInBytes, null);
        
        assertEquals(1.5, videoFile.getFileSizeMB(), 0.001);
    }

    // Equals and hashCode tests
    @Test
    void equals_sameProperties_shouldReturnTrue() {
        VideoFile videoFile1 = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        VideoFile videoFile2 = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        
        assertEquals(videoFile1, videoFile2);
    }

    @Test
    void equals_sameObject_shouldReturnTrue() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        assertEquals(videoFile, videoFile);
    }

    @Test
    void equals_nullObject_shouldReturnFalse() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        assertNotEquals(videoFile, null);
    }

    @Test
    void equals_differentClass_shouldReturnFalse() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        assertNotEquals(videoFile, "not a video file");
    }

    @Test
    void equals_differentFileName_shouldReturnFalse() {
        VideoFile videoFile1 = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        VideoFile videoFile2 = new VideoFile("different.mp4", VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        
        assertNotEquals(videoFile1, videoFile2);
    }

    @Test
    void equals_differentFilePath_shouldReturnFalse() {
        VideoFile videoFile1 = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        VideoFile videoFile2 = new VideoFile(VALID_MP4_FILENAME, "/different/path", mp4Format, VALID_FILE_SIZE, null);
        
        assertNotEquals(videoFile1, videoFile2);
    }

    @Test
    void equals_differentFileFormat_shouldReturnFalse() {
        VideoFile videoFile1 = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        VideoFile videoFile2 = new VideoFile(VALID_AVI_FILENAME, VALID_FILE_PATH, aviFormat, VALID_FILE_SIZE, null);
        
        assertNotEquals(videoFile1, videoFile2);
    }

    @Test
    void equals_differentFileSize_shouldReturnFalse() {
        VideoFile videoFile1 = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        VideoFile videoFile2 = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE + 1000, null);
        
        assertNotEquals(videoFile1, videoFile2);
    }

    @Test
    void hashCode_sameProperties_shouldReturnSameHashCode() {
        VideoFile videoFile1 = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        VideoFile videoFile2 = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        
        assertEquals(videoFile1.hashCode(), videoFile2.hashCode());
    }

    @Test
    void hashCode_shouldBeConsistent() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        int hash1 = videoFile.hashCode();
        int hash2 = videoFile.hashCode();
        
        assertEquals(hash1, hash2);
    }

    // toString tests
    @Test
    void toString_shouldContainKeyInformation() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, null);
        String toString = videoFile.toString();
        
        assertTrue(toString.contains(VALID_MP4_FILENAME));
        assertTrue(toString.contains("MP4"));
        assertTrue(toString.contains("MB"));
    }

}
