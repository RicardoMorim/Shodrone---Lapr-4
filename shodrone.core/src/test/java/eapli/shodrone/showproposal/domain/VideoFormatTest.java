package eapli.shodrone.showproposal.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for VideoFormat enum (US315)
 */
class VideoFormatTest {

    // Extension validation tests
    @Test
    void getExtension_MP4_shouldReturnCorrectExtension() {
        assertEquals("mp4", VideoFormat.MP4.getExtension());
    }

    @Test
    void getExtension_AVI_shouldReturnCorrectExtension() {
        assertEquals("avi", VideoFormat.AVI.getExtension());
    }

    @Test
    void getExtension_MOV_shouldReturnCorrectExtension() {
        assertEquals("mov", VideoFormat.MOV.getExtension());
    }

    // isSupported method tests
    @Test
    void isSupported_validMP4Extension_shouldReturnTrue() {
        assertTrue(VideoFormat.isSupported("mp4"));
        assertTrue(VideoFormat.isSupported("MP4"));
        assertTrue(VideoFormat.isSupported(".mp4"));
        assertTrue(VideoFormat.isSupported(".MP4"));
    }

    @Test
    void isSupported_validAVIExtension_shouldReturnTrue() {
        assertTrue(VideoFormat.isSupported("avi"));
        assertTrue(VideoFormat.isSupported("AVI"));
        assertTrue(VideoFormat.isSupported(".avi"));
        assertTrue(VideoFormat.isSupported(".AVI"));
    }

    @Test
    void isSupported_validMOVExtension_shouldReturnTrue() {
        assertTrue(VideoFormat.isSupported("mov"));
        assertTrue(VideoFormat.isSupported("MOV"));
        assertTrue(VideoFormat.isSupported(".mov"));
        assertTrue(VideoFormat.isSupported(".MOV"));
    }

    @Test
    void isSupported_unsupportedExtension_shouldReturnFalse() {
        assertFalse(VideoFormat.isSupported("wmv"));
        assertFalse(VideoFormat.isSupported("mkv"));
        assertFalse(VideoFormat.isSupported("flv"));
        assertFalse(VideoFormat.isSupported("webm"));
        assertFalse(VideoFormat.isSupported("3gp"));
    }

    @Test
    void isSupported_nullExtension_shouldReturnFalse() {
        assertFalse(VideoFormat.isSupported(null));
    }

    @Test
    void isSupported_emptyExtension_shouldReturnFalse() {
        assertFalse(VideoFormat.isSupported(""));
    }

    @Test
    void isSupported_blankExtension_shouldReturnFalse() {
        assertFalse(VideoFormat.isSupported("   "));
    }

    @Test
    void isSupported_onlyDotExtension_shouldReturnFalse() {
        assertFalse(VideoFormat.isSupported("."));
    }

    @Test
    void isSupported_mixedCaseExtensions_shouldReturnTrue() {
        assertTrue(VideoFormat.isSupported("Mp4"));
        assertTrue(VideoFormat.isSupported("aVi"));
        assertTrue(VideoFormat.isSupported("MoV"));
        assertTrue(VideoFormat.isSupported(".Mp4"));
        assertTrue(VideoFormat.isSupported(".AvI"));
        assertTrue(VideoFormat.isSupported(".mOV"));
    }

    // fromExtension method tests
    @Test
    void fromExtension_validMP4Extension_shouldReturnMP4() {
        assertEquals(VideoFormat.MP4, VideoFormat.fromExtension("mp4"));
        assertEquals(VideoFormat.MP4, VideoFormat.fromExtension("MP4"));
        assertEquals(VideoFormat.MP4, VideoFormat.fromExtension(".mp4"));
        assertEquals(VideoFormat.MP4, VideoFormat.fromExtension(".MP4"));
        assertEquals(VideoFormat.MP4, VideoFormat.fromExtension("Mp4"));
    }

    @Test
    void fromExtension_validAVIExtension_shouldReturnAVI() {
        assertEquals(VideoFormat.AVI, VideoFormat.fromExtension("avi"));
        assertEquals(VideoFormat.AVI, VideoFormat.fromExtension("AVI"));
        assertEquals(VideoFormat.AVI, VideoFormat.fromExtension(".avi"));
        assertEquals(VideoFormat.AVI, VideoFormat.fromExtension(".AVI"));
        assertEquals(VideoFormat.AVI, VideoFormat.fromExtension("AvI"));
    }

    @Test
    void fromExtension_validMOVExtension_shouldReturnMOV() {
        assertEquals(VideoFormat.MOV, VideoFormat.fromExtension("mov"));
        assertEquals(VideoFormat.MOV, VideoFormat.fromExtension("MOV"));
        assertEquals(VideoFormat.MOV, VideoFormat.fromExtension(".mov"));
        assertEquals(VideoFormat.MOV, VideoFormat.fromExtension(".MOV"));
        assertEquals(VideoFormat.MOV, VideoFormat.fromExtension("MoV"));
    }

    @Test
    void fromExtension_unsupportedExtension_shouldThrowIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                VideoFormat.fromExtension("wmv"));
        
        assertTrue(exception.getMessage().contains("Unsupported video format"));
        assertTrue(exception.getMessage().contains("wmv"));
    }

    @Test
    void fromExtension_nullExtension_shouldThrowIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                VideoFormat.fromExtension(null));
        
        assertTrue(exception.getMessage().contains("Extension cannot be null or empty"));
    }

    @Test
    void fromExtension_emptyExtension_shouldThrowIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                VideoFormat.fromExtension(""));
        
        assertTrue(exception.getMessage().contains("Extension cannot be null or empty"));
    }

    @Test
    void fromExtension_blankExtension_shouldThrowIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                VideoFormat.fromExtension("   "));
        
        assertTrue(exception.getMessage().contains("Extension cannot be null or empty"));
    }

    @Test
    void fromExtension_withDotPrefix_shouldWorkCorrectly() {
        assertEquals(VideoFormat.MP4, VideoFormat.fromExtension(".mp4"));
        assertEquals(VideoFormat.AVI, VideoFormat.fromExtension(".avi"));
        assertEquals(VideoFormat.MOV, VideoFormat.fromExtension(".mov"));
    }

    @Test
    void fromExtension_withoutDotPrefix_shouldWorkCorrectly() {
        assertEquals(VideoFormat.MP4, VideoFormat.fromExtension("mp4"));
        assertEquals(VideoFormat.AVI, VideoFormat.fromExtension("avi"));
        assertEquals(VideoFormat.MOV, VideoFormat.fromExtension("mov"));
    }

    // Enum completeness tests
    @Test
    void values_shouldContainAllExpectedFormats() {
        VideoFormat[] formats = VideoFormat.values();
        
        assertEquals(3, formats.length);
        assertTrue(java.util.Arrays.asList(formats).contains(VideoFormat.MP4));
        assertTrue(java.util.Arrays.asList(formats).contains(VideoFormat.AVI));
        assertTrue(java.util.Arrays.asList(formats).contains(VideoFormat.MOV));
    }

    @Test
    void valueOf_shouldReturnCorrectEnum() {
        assertEquals(VideoFormat.MP4, VideoFormat.valueOf("MP4"));
        assertEquals(VideoFormat.AVI, VideoFormat.valueOf("AVI"));
        assertEquals(VideoFormat.MOV, VideoFormat.valueOf("MOV"));
    }

    @Test
    void valueOf_invalidName_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                VideoFormat.valueOf("WMV"));
    }

    // Case sensitivity tests
    @Test
    void isSupported_caseInsensitive_shouldWork() {
        // Test various case combinations
        assertTrue(VideoFormat.isSupported("mp4"));
        assertTrue(VideoFormat.isSupported("MP4"));
        assertTrue(VideoFormat.isSupported("Mp4"));
        assertTrue(VideoFormat.isSupported("mP4"));
        
        assertTrue(VideoFormat.isSupported("avi"));
        assertTrue(VideoFormat.isSupported("AVI"));
        assertTrue(VideoFormat.isSupported("Avi"));
        assertTrue(VideoFormat.isSupported("aVi"));
        
        assertTrue(VideoFormat.isSupported("mov"));
        assertTrue(VideoFormat.isSupported("MOV"));
        assertTrue(VideoFormat.isSupported("Mov"));
        assertTrue(VideoFormat.isSupported("mOv"));
    }

    @Test
    void fromExtension_caseInsensitive_shouldWork() {
        // Test various case combinations
        assertEquals(VideoFormat.MP4, VideoFormat.fromExtension("mp4"));
        assertEquals(VideoFormat.MP4, VideoFormat.fromExtension("MP4"));
        assertEquals(VideoFormat.MP4, VideoFormat.fromExtension("Mp4"));
        assertEquals(VideoFormat.MP4, VideoFormat.fromExtension("mP4"));
        
        assertEquals(VideoFormat.AVI, VideoFormat.fromExtension("avi"));
        assertEquals(VideoFormat.AVI, VideoFormat.fromExtension("AVI"));
        assertEquals(VideoFormat.AVI, VideoFormat.fromExtension("Avi"));
        assertEquals(VideoFormat.AVI, VideoFormat.fromExtension("aVi"));
        
        assertEquals(VideoFormat.MOV, VideoFormat.fromExtension("mov"));
        assertEquals(VideoFormat.MOV, VideoFormat.fromExtension("MOV"));
        assertEquals(VideoFormat.MOV, VideoFormat.fromExtension("Mov"));
        assertEquals(VideoFormat.MOV, VideoFormat.fromExtension("mOv"));
    }

    // Edge case tests
    @Test
    void isSupported_extensionWithSpaces_shouldReturnFalse() {
        assertFalse(VideoFormat.isSupported(" mp4"));
        assertFalse(VideoFormat.isSupported("mp4 "));
        assertFalse(VideoFormat.isSupported(" mp4 "));
    }

    @Test
    void fromExtension_extensionWithSpaces_shouldThrowException() {
        // The trim() in isSupported should make these fail
        assertThrows(IllegalArgumentException.class, () ->
                VideoFormat.fromExtension(" mp4"));
        assertThrows(IllegalArgumentException.class, () ->
                VideoFormat.fromExtension("mp4 "));
        assertThrows(IllegalArgumentException.class, () ->
                VideoFormat.fromExtension(" mp4 "));
    }
}
