package eapli.shodrone.showproposal.domain;

import eapli.shodrone.customer.domain.Address;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.CustomerName;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.showrequest.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for ShowProposal video functionality (US315)
 * Tests the video-related methods: addVideo, removeVideo, hasVideo, getVideoFile
 */
class ShowProposalVideoTest {    private Customer customer;
    private ShowRequest showRequest;
    private VideoFile validVideoFile;
    
    private static final String VIDEO_FILENAME = "simulation_video.mp4";
    private static final String VIDEO_PATH = "/uploads/videos/simulation_video.mp4";
    private static final Long VIDEO_SIZE = 100L * 1024 * 1024; // 100MB
    private static final LocalDate DUMMY_DATE = LocalDate.of(2025, 1, 1);
    private static final byte[] DUMMY_VIDEO_CONTENT = new byte[]{1, 2, 3, 4, 5}; // Dummy video content for tests

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        // Setup customer and show request
        customer = new Customer(
                VATNumber.valueOf("PT123456789"),
                Address.valueOf("Street", "City", "1234-567", "Country"),
                CustomerName.valueOf("Test Customer")
        );

        Place place = Place.valueOf("Test Street", "Test City", "1234-567", "Test Country");
        Time time = Time.valueOf(LocalTime.of(10, 0).atDate(DUMMY_DATE));
        RequestedDroneCount requestedDroneCount = RequestedDroneCount.valueOf(10);
        Duration duration = Duration.valueOf(60);
        ShowDescription description = ShowDescription.valueOf("Test Show");
        ExclusivityRequirements exclusivityRequirements = ExclusivityRequirements.valueOf("Standard exclusivity");

        showRequest = new ShowRequest(customer, place, time, requestedDroneCount, duration, description, exclusivityRequirements);
          // Setup valid video file for testing
        validVideoFile = new VideoFile(VIDEO_FILENAME, VIDEO_PATH, VideoFormat.MP4, VIDEO_SIZE, DUMMY_VIDEO_CONTENT);
    }

    private ShowProposal createValidShowProposal() {
        CreatedBy creator = CreatedBy.valueOf("test.user@company.com");
        return new ShowProposal(showRequest, creator);
    }

    /**
     * Add video valid video file should add video.
     */
// addVideo tests
    @Test
    void addVideo_validVideoFile_shouldAddVideo() {
        ShowProposal proposal = createValidShowProposal();
        
        proposal.addVideo(validVideoFile);
        
        assertTrue(proposal.hasVideo());
        Optional<VideoFile> retrievedVideo = proposal.getVideoFile();
        assertTrue(retrievedVideo.isPresent());
        assertEquals(validVideoFile, retrievedVideo.get());
    }

    /**
     * Add video null video file should throw illegal argument exception.
     */
    @Test
    void addVideo_nullVideoFile_shouldThrowIllegalArgumentException() {
        ShowProposal proposal = createValidShowProposal();
        
        assertThrows(IllegalArgumentException.class, () -> proposal.addVideo(null));
    }

    /**
     * Add video replacing existing video should replace video.
     */
    @Test
    void addVideo_replacingExistingVideo_shouldReplaceVideo() {
        ShowProposal proposal = createValidShowProposal();
        
        // Add first video
        proposal.addVideo(validVideoFile);
        assertTrue(proposal.hasVideo());
          // Create and add second video
        VideoFile secondVideo = new VideoFile("second_video.avi", "/uploads/second.avi", VideoFormat.AVI, VIDEO_SIZE, DUMMY_VIDEO_CONTENT);
        proposal.addVideo(secondVideo);
        
        // Should still have only one video, but it should be the second one
        assertTrue(proposal.hasVideo());
        Optional<VideoFile> retrievedVideo = proposal.getVideoFile();
        assertTrue(retrievedVideo.isPresent());
        assertEquals(secondVideo, retrievedVideo.get());
        assertNotEquals(validVideoFile, retrievedVideo.get());
    }

    /**
     * Remove video with existing video should remove video.
     */
// removeVideo tests
    @Test
    void removeVideo_withExistingVideo_shouldRemoveVideo() {
        ShowProposal proposal = createValidShowProposal();
        
        // Add video first
        proposal.addVideo(validVideoFile);
        assertTrue(proposal.hasVideo());
        
        // Remove video
        proposal.removeVideo();
        
        assertFalse(proposal.hasVideo());
        Optional<VideoFile> retrievedVideo = proposal.getVideoFile();
        assertTrue(retrievedVideo.isEmpty());
    }

    /**
     * Remove video without video should not throw exception.
     */
    @Test
    void removeVideo_withoutVideo_shouldNotThrowException() {
        ShowProposal proposal = createValidShowProposal();
        
        // Ensure no video exists
        assertFalse(proposal.hasVideo());
        
        // Should not throw exception when removing non-existent video
        assertDoesNotThrow(() -> proposal.removeVideo());
        
        // Should still have no video
        assertFalse(proposal.hasVideo());
    }

    /**
     * Has video with video should return true.
     */
// hasVideo tests
    @Test
    void hasVideo_withVideo_shouldReturnTrue() {
        ShowProposal proposal = createValidShowProposal();
        
        proposal.addVideo(validVideoFile);
        
        assertTrue(proposal.hasVideo());
    }

    /**
     * Has video without video should return false.
     */
    @Test
    void hasVideo_withoutVideo_shouldReturnFalse() {
        ShowProposal proposal = createValidShowProposal();
        
        assertFalse(proposal.hasVideo());
    }

    /**
     * Has video after video removal should return false.
     */
    @Test
    void hasVideo_afterVideoRemoval_shouldReturnFalse() {
        ShowProposal proposal = createValidShowProposal();
        
        proposal.addVideo(validVideoFile);
        assertTrue(proposal.hasVideo());
        
        proposal.removeVideo();
        assertFalse(proposal.hasVideo());
    }

    /**
     * Gets video file with video should return optional with video.
     */
// getVideoFile tests
    @Test
    void getVideoFile_withVideo_shouldReturnOptionalWithVideo() {
        ShowProposal proposal = createValidShowProposal();
        
        proposal.addVideo(validVideoFile);
        
        Optional<VideoFile> retrievedVideo = proposal.getVideoFile();
        assertTrue(retrievedVideo.isPresent());
        assertEquals(validVideoFile, retrievedVideo.get());
    }

    /**
     * Gets video file without video should return empty optional.
     */
    @Test
    void getVideoFile_withoutVideo_shouldReturnEmptyOptional() {
        ShowProposal proposal = createValidShowProposal();
        
        Optional<VideoFile> retrievedVideo = proposal.getVideoFile();
        assertTrue(retrievedVideo.isEmpty());
        assertFalse(retrievedVideo.isPresent());
    }

    /**
     * Gets video file after video removal should return empty optional.
     */
    @Test
    void getVideoFile_afterVideoRemoval_shouldReturnEmptyOptional() {
        ShowProposal proposal = createValidShowProposal();
        
        proposal.addVideo(validVideoFile);
        proposal.removeVideo();
        
        Optional<VideoFile> retrievedVideo = proposal.getVideoFile();
        assertTrue(retrievedVideo.isEmpty());
    }

    /**
     * Video operations multiple operations should work correctly.
     */
// Complex workflow tests
    @Test
    void videoOperations_multipleOperations_shouldWorkCorrectly() {
        ShowProposal proposal = createValidShowProposal();
        
        // Initially no video
        assertFalse(proposal.hasVideo());
        assertTrue(proposal.getVideoFile().isEmpty());
        
        // Add video
        proposal.addVideo(validVideoFile);
        assertTrue(proposal.hasVideo());
        assertTrue(proposal.getVideoFile().isPresent());
        assertEquals(validVideoFile, proposal.getVideoFile().get());
          // Replace with different video
        VideoFile newVideo = new VideoFile("new_video.mov", "/uploads/new.mov", VideoFormat.MOV, VIDEO_SIZE / 2, DUMMY_VIDEO_CONTENT);
        proposal.addVideo(newVideo);
        assertTrue(proposal.hasVideo());
        assertEquals(newVideo, proposal.getVideoFile().get());
        
        // Remove video
        proposal.removeVideo();
        assertFalse(proposal.hasVideo());
        assertTrue(proposal.getVideoFile().isEmpty());
        
        // Add video again
        proposal.addVideo(validVideoFile);
        assertTrue(proposal.hasVideo());
        assertEquals(validVideoFile, proposal.getVideoFile().get());
    }

    /**
     * Video operations with different video formats should work correctly.
     */
    @Test
    void videoOperations_withDifferentVideoFormats_shouldWorkCorrectly() {
        ShowProposal proposal = createValidShowProposal();
          // Test MP4
        VideoFile mp4Video = new VideoFile("video.mp4", "/path/video.mp4", VideoFormat.MP4, VIDEO_SIZE, DUMMY_VIDEO_CONTENT);
        proposal.addVideo(mp4Video);
        assertEquals(mp4Video, proposal.getVideoFile().get());
        
        // Test AVI
        VideoFile aviVideo = new VideoFile("video.avi", "/path/video.avi", VideoFormat.AVI, VIDEO_SIZE, DUMMY_VIDEO_CONTENT);
        proposal.addVideo(aviVideo);
        assertEquals(aviVideo, proposal.getVideoFile().get());
        
        // Test MOV
        VideoFile movVideo = new VideoFile("video.mov", "/path/video.mov", VideoFormat.MOV, VIDEO_SIZE, DUMMY_VIDEO_CONTENT);
        proposal.addVideo(movVideo);
        assertEquals(movVideo, proposal.getVideoFile().get());
    }

    /**
     * Video operations with large video file should work correctly.
     */
    @Test
    void videoOperations_withLargeVideoFile_shouldWorkCorrectly() {
        ShowProposal proposal = createValidShowProposal();
          // Test with maximum allowed size (500MB)
        Long maxSize = 500L * 1024 * 1024;
        VideoFile largeVideo = new VideoFile("large_video.mp4", "/path/large.mp4", VideoFormat.MP4, maxSize, DUMMY_VIDEO_CONTENT);
        
        proposal.addVideo(largeVideo);
        
        assertTrue(proposal.hasVideo());
        assertEquals(largeVideo, proposal.getVideoFile().get());
        assertEquals(500.0, proposal.getVideoFile().get().getFileSizeMB(), 0.001);
    }

    /**
     * Proposal initial state should have no video.
     */
    @Test
    void proposal_initialState_shouldHaveNoVideo() {
        ShowProposal proposal = createValidShowProposal();
        
        // Verify that newly created proposals have no video by default
        assertFalse(proposal.hasVideo());
        assertTrue(proposal.getVideoFile().isEmpty());
    }

    /**
     * Add video with minimum valid size should work.
     */
    @Test
    void addVideo_withMinimumValidSize_shouldWork() {
        ShowProposal proposal = createValidShowProposal();
        
        VideoFile smallVideo = new VideoFile("small.mp4", "/path/small.mp4", VideoFormat.MP4, 1L, DUMMY_VIDEO_CONTENT);
        proposal.addVideo(smallVideo);
        
        assertTrue(proposal.hasVideo());
        assertEquals(smallVideo, proposal.getVideoFile().get());
    }

    /**
     * Add video consecutive replacements should work.
     */
    @Test
    void addVideo_consecutiveReplacements_shouldWork() {
        ShowProposal proposal = createValidShowProposal();
          // Add first video
        VideoFile video1 = new VideoFile("video1.mp4", "/path/video1.mp4", VideoFormat.MP4, VIDEO_SIZE, DUMMY_VIDEO_CONTENT);
        proposal.addVideo(video1);
        assertEquals(video1, proposal.getVideoFile().get());
        
        // Replace with second video
        VideoFile video2 = new VideoFile("video2.avi", "/path/video2.avi", VideoFormat.AVI, VIDEO_SIZE, DUMMY_VIDEO_CONTENT);
        proposal.addVideo(video2);
        assertEquals(video2, proposal.getVideoFile().get());
        assertNotEquals(video1, proposal.getVideoFile().get());
        
        // Replace with third video
        VideoFile video3 = new VideoFile("video3.mov", "/path/video3.mov", VideoFormat.MOV, VIDEO_SIZE, DUMMY_VIDEO_CONTENT);
        proposal.addVideo(video3);
        assertEquals(video3, proposal.getVideoFile().get());
        assertNotEquals(video2, proposal.getVideoFile().get());
        
        // Should still have only one video
        assertTrue(proposal.hasVideo());
    }

    /**
     * Remove video multiple consecutive removals should work.
     */
    @Test
    void removeVideo_multipleConsecutiveRemovals_shouldWork() {
        ShowProposal proposal = createValidShowProposal();
        
        // Add video
        proposal.addVideo(validVideoFile);
        assertTrue(proposal.hasVideo());
        
        // Remove video multiple times
        proposal.removeVideo();
        assertFalse(proposal.hasVideo());
        
        proposal.removeVideo(); // Should not throw
        assertFalse(proposal.hasVideo());
        
        proposal.removeVideo(); // Should not throw
        assertFalse(proposal.hasVideo());
    }

    /**
     * Video operations edge case filenames should work.
     */
    @Test
    void videoOperations_edgeCaseFilenames_shouldWork() {
        ShowProposal proposal = createValidShowProposal();
          // Test with filename containing numbers and special characters
        VideoFile specialVideo = new VideoFile("video_test-123.mp4", "/uploads/special/video_test-123.mp4", VideoFormat.MP4, VIDEO_SIZE, DUMMY_VIDEO_CONTENT);
        proposal.addVideo(specialVideo);
        
        assertTrue(proposal.hasVideo());
        assertEquals(specialVideo, proposal.getVideoFile().get());
        assertEquals("video_test-123.mp4", proposal.getVideoFile().get().getFileName());
    }
}
