package eapli.shodrone.showrequest.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Show request code test.
 */
class ShowRequestCodeTest {

    /**
     * Value of valid code creates instance.
     */
    @Test
    void valueOf_validCode_createsInstance() {
        String code = "000001";
        ShowRequestCode src = ShowRequestCode.valueOf(Long.parseLong(code));
        assertNotNull(src);
        assertEquals("SR-" + code, src.toString());
    }

    /**
     * Value of null code throws illegal argument exception.
     */
    @Test
    void valueOf_nullCode_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> ShowRequestCode.valueOf(null));
    }

    /**
     * Value of empty code throws illegal argument exception.
     */
    @Test
    void valueOf_emptyCode_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> ShowRequestCode.valueOf(Long.valueOf("")));
    }

    /**
     * Value of blank code throws illegal argument exception.
     */
    @Test
    void valueOf_blankCode_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> ShowRequestCode.valueOf(Long.valueOf("   ")));
    }

    /**
     * Value returns correct value.
     */
    @Test
    void value_returnsCorrectValue() {
        String code = "000001";
        ShowRequestCode src = ShowRequestCode.valueOf(Long.valueOf(code));
        assertEquals("SR-" + code, src.toString());
    }


    /**
     * Equals same value returns true.
     */
    @Test
    void equals_sameValue_returnsTrue() {
        ShowRequestCode src1 = ShowRequestCode.valueOf(Long.valueOf("2"));
        ShowRequestCode src2 = ShowRequestCode.valueOf(Long.valueOf("2"));
        assertEquals(src1, src2);
    }

    /**
     * Equals different value returns false.
     */
    @Test
    void equals_differentValue_returnsFalse() {
        ShowRequestCode src1 = ShowRequestCode.valueOf(Long.valueOf("3"));
        ShowRequestCode src2 = ShowRequestCode.valueOf(Long.valueOf("1"));
        assertNotEquals(src1, src2);
    }

    /**
     * Hash code consistent for equal objects.
     */
    @Test
    void hashCode_consistentForEqualObjects() {
        ShowRequestCode src1 = ShowRequestCode.valueOf(Long.valueOf("1"));
        ShowRequestCode src2 = ShowRequestCode.valueOf(Long.valueOf("1"));
        assertEquals(src1.hashCode(), src2.hashCode());
    }

    /**
     * To string returns correct string.
     */
    @Test
    void toString_returnsCorrectString() {
        String code = "000123";
        ShowRequestCode src = ShowRequestCode.valueOf(Long.valueOf(code));
        assertEquals("SR-" + code, src.toString());
    }
}
