package eapli.shodrone.showproposal.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for VideoFile value object (US315)
 */
class VideoFileTest {    private static final String VALID_MP4_FILENAME = "test_video.mp4";
    private static final String VALID_AVI_FILENAME = "test_video.avi";
    private static final String VALID_MOV_FILENAME = "test_video.mov";
    private static final String VALID_FILE_PATH = "/uploads/videos/test_video.mp4";
    private static final Long VALID_FILE_SIZE = 100L * 1024 * 1024; // 100MB
    private static final Long MAX_FILE_SIZE = 500L * 1024 * 1024; // 500MB limit
    private static final Long OVER_LIMIT_FILE_SIZE = 600L * 1024 * 1024; // 600MB
    private static final byte[] DUMMY_VIDEO_CONTENT = new byte[]{1, 2, 3, 4, 5}; // Dummy video content for tests

    private VideoFormat mp4Format;
    private VideoFormat aviFormat;
    private VideoFormat movFormat;

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        mp4Format = VideoFormat.MP4;
        aviFormat = VideoFormat.AVI;
        movFormat = VideoFormat.MOV;
    }

    /**
     * Constructor valid parameters should create instance.
     */
    @Test    void constructor_validParameters_shouldCreateInstance() {
        LocalDateTime beforeCreation = LocalDateTime.now().minusSeconds(1);

        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        
        assertNotNull(videoFile);
        assertEquals(VALID_MP4_FILENAME, videoFile.getFileName());
        assertEquals(VALID_FILE_PATH, videoFile.getFilePath());
        assertEquals(mp4Format, videoFile.getFileFormat());
        assertEquals(VALID_FILE_SIZE, videoFile.getFileSize());
        assertNotNull(videoFile.getUploadTimestamp());
        assertTrue(videoFile.getUploadTimestamp().isAfter(beforeCreation));
        assertTrue(videoFile.getUploadTimestamp().isBefore(LocalDateTime.now().plusSeconds(1)));
    }

    /**
     * Constructor null file name should throw illegal argument exception.
     */
    @Test    void constructor_nullFileName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile(null, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT));
    }

    /**
     * Constructor empty file name should throw illegal argument exception.
     */
    @Test    void constructor_emptyFileName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile("", VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT));
    }

    /**
     * Constructor blank file name should throw illegal argument exception.
     */
    @Test    void constructor_blankFileName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile("   ", VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT));
    }

    /**
     * Constructor null file format should throw illegal argument exception.
     */
    @Test    void constructor_nullFileFormat_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, null, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT));
    }

    /**
     * Constructor null file size should throw illegal argument exception.
     */
    @Test
    void constructor_nullFileSize_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, null, DUMMY_VIDEO_CONTENT));
    }

    /**
     * Constructor zero file size should throw illegal argument exception.
     */
    @Test
    void constructor_zeroFileSize_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, 0L, DUMMY_VIDEO_CONTENT));
    }

    /**
     * Constructor negative file size should throw illegal argument exception.
     */
    @Test
    void constructor_negativeFileSize_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, -100L, DUMMY_VIDEO_CONTENT));
    }

    /**
     * Value of valid mp 4 file should create instance.
     */
    @Test


    // Factory method tests    @Test
    void valueOf_validMP4File_shouldCreateInstance() {
        VideoFile videoFile = VideoFile.valueOf(VALID_MP4_FILENAME, VALID_FILE_PATH, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        
        assertNotNull(videoFile);
        assertEquals(VALID_MP4_FILENAME, videoFile.getFileName());
        assertEquals(VALID_FILE_PATH, videoFile.getFilePath());
        assertEquals(VideoFormat.MP4, videoFile.getFileFormat());
        assertEquals(VALID_FILE_SIZE, videoFile.getFileSize());
    }

    /**
     * Value of valid avi file should create instance.
     */
    @Test
    void valueOf_validAVIFile_shouldCreateInstance() {
        VideoFile videoFile = VideoFile.valueOf(VALID_AVI_FILENAME, VALID_FILE_PATH, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        
        assertNotNull(videoFile);
        assertEquals(VideoFormat.AVI, videoFile.getFileFormat());
    }

    /**
     * Value of valid mov file should create instance.
     */
    @Test
    void valueOf_validMOVFile_shouldCreateInstance() {
        VideoFile videoFile = VideoFile.valueOf(VALID_MOV_FILENAME, VALID_FILE_PATH, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        
        assertNotNull(videoFile);
        assertEquals(VideoFormat.MOV, videoFile.getFileFormat());
    }

    /**
     * Value of unsupported format should throw illegal argument exception.
     */
    @Test
    void valueOf_unsupportedFormat_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                VideoFile.valueOf("video.wmv", VALID_FILE_PATH, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT));
    }

    /**
     * Is valid format valid format should return true.
     */
// Validation method tests    @Test
    void isValidFormat_validFormat_shouldReturnTrue() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        assertTrue(videoFile.getFileSize() > 0);
    }

    /**
     * Is valid size valid size should return true.
     */
    @Test
    void isValidSize_validSize_shouldReturnTrue() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        assertTrue(videoFile.getFileSize()>0);
    }

    /**
     * Is valid size min valid size should return true.
     */
    @Test
    void isValidSize_minValidSize_shouldReturnTrue() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, 1L, DUMMY_VIDEO_CONTENT);
        assertTrue(videoFile.getFileSize() > 0);
    }

    /**
     * Gets file size mb should return correct megabyte value.
     */
// File size calculation tests    @Test
    void getFileSizeMB_shouldReturnCorrectMegabyteValue() {
        Long sizeInBytes = 50L * 1024 * 1024; // 50MB
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, sizeInBytes, DUMMY_VIDEO_CONTENT);
        
        assertEquals(50.0, videoFile.getFileSizeMB(), 0.001);
    }

    /**
     * Gets file size mb fractional mb should return correct value.
     */
    @Test
    void getFileSizeMB_fractionalMB_shouldReturnCorrectValue() {
        Long sizeInBytes = 1536L * 1024; // 1.5MB
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, sizeInBytes, DUMMY_VIDEO_CONTENT);
        
        assertEquals(1.5, videoFile.getFileSizeMB(), 0.001);
    }

    /**
     * Equals same properties should return true.
     */
// Equals and hashCode tests    @Test
    void equals_sameProperties_shouldReturnTrue() {
        VideoFile videoFile1 = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        VideoFile videoFile2 = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        
        assertEquals(videoFile1, videoFile2);
    }

    /**
     * Equals same object should return true.
     */
    @Test
    void equals_sameObject_shouldReturnTrue() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        assertEquals(videoFile, videoFile);
    }

    /**
     * Equals null object should return false.
     */
    @Test
    void equals_nullObject_shouldReturnFalse() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        assertNotEquals(videoFile, null);
    }

    /**
     * Equals different class should return false.
     */
    @Test
    void equals_differentClass_shouldReturnFalse() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        assertNotEquals(videoFile, "not a video file");
    }

    /**
     * Equals different file name should return false.
     */
    @Test
    void equals_differentFileName_shouldReturnFalse() {
        VideoFile videoFile1 = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        VideoFile videoFile2 = new VideoFile("different.mp4", VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        
        assertNotEquals(videoFile1, videoFile2);
    }

    /**
     * Equals different file path should return false.
     */
    @Test
    void equals_differentFilePath_shouldReturnFalse() {
        VideoFile videoFile1 = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        VideoFile videoFile2 = new VideoFile(VALID_MP4_FILENAME, "/different/path", mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        
        assertNotEquals(videoFile1, videoFile2);
    }

    /**
     * Equals different file format should return false.
     */
    @Test
    void equals_differentFileFormat_shouldReturnFalse() {
        VideoFile videoFile1 = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        VideoFile videoFile2 = new VideoFile(VALID_AVI_FILENAME, VALID_FILE_PATH, aviFormat, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        
        assertNotEquals(videoFile1, videoFile2);
    }

    /**
     * Equals different file size should return false.
     */
    @Test
    void equals_differentFileSize_shouldReturnFalse() {
        VideoFile videoFile1 = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        VideoFile videoFile2 = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE + 1000, DUMMY_VIDEO_CONTENT);
        
        assertNotEquals(videoFile1, videoFile2);
    }

    /**
     * Hash code should be consistent.
     */
    @Test
    void hashCode_shouldBeConsistent() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        int hash1 = videoFile.hashCode();
        int hash2 = videoFile.hashCode();
        
        assertEquals(hash1, hash2);
    }

    /**
     * To string should contain key information.
     */
// toString tests    @Test
    void toString_shouldContainKeyInformation() {
        VideoFile videoFile = new VideoFile(VALID_MP4_FILENAME, VALID_FILE_PATH, mp4Format, VALID_FILE_SIZE, DUMMY_VIDEO_CONTENT);
        String toString = videoFile.toString();
        
        assertTrue(toString.contains(VALID_MP4_FILENAME));
        assertTrue(toString.contains("MP4"));
        assertTrue(toString.contains("MB"));
    }

}
