package eapli.shodrone.figurecategory.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Category code test.
 */
class CategoryCodeTest {

    /**
     * Value of valid code creates instance.
     */
    @Test
    void valueOf_validCode_createsInstance() {
        String validCode = "VALID-CODE-123";
        CategoryCode categoryCode = CategoryCode.valueOf(validCode);
        assertNotNull(categoryCode);
        assertEquals(validCode, categoryCode.toString());
    }

    /**
     * Value of valid code min length creates instance.
     */
    @Test
    void valueOf_validCodeMinLength_createsInstance() {
        String validCode = "ABC";
        CategoryCode categoryCode = CategoryCode.valueOf(validCode);
        assertNotNull(categoryCode);
        assertEquals(validCode, categoryCode.toString());
    }

    /**
     * Value of valid code max length creates instance.
     */
    @Test
    void valueOf_validCodeMaxLength_createsInstance() {
        String validCode = "THIS-IS-A-VALID-CODE"; // 20 chars
        CategoryCode categoryCode = CategoryCode.valueOf(validCode);
        assertNotNull(categoryCode);
        assertEquals(validCode, categoryCode.toString());
    }

    /**
     * Value of null code throws illegal argument exception.
     */
    @Test
    void valueOf_nullCode_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryCode.valueOf(null));
    }

    /**
     * Value of empty code throws illegal argument exception.
     */
    @Test
    void valueOf_emptyCode_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryCode.valueOf(""));
    }

    /**
     * Value of code too short throws illegal argument exception.
     */
    @Test
    void valueOf_codeTooShort_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryCode.valueOf("AB"));
    }

    /**
     * Value of code too long throws illegal argument exception.
     */
    @Test
    void valueOf_codeTooLong_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryCode.valueOf("THIS-CODE-IS-WAY-TOO-LONG"));
    }

    /**
     * Value of code with lowercase throws illegal argument exception.
     */
    @Test
    void valueOf_codeWithLowercase_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryCode.valueOf("invalid-code"));
    }

    /**
     * Value of code with invalid chars throws illegal argument exception.
     */
    @Test
    void valueOf_codeWithInvalidChars_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryCode.valueOf("CODE_WITH_UNDERSCORE"));
        assertThrows(IllegalArgumentException.class, () -> CategoryCode.valueOf("CODE!@#"));
    }

    /**
     * Equals same code returns true.
     */
    @Test
    void equals_sameCode_returnsTrue() {
        CategoryCode code1 = CategoryCode.valueOf("TEST-CODE");
        CategoryCode code2 = CategoryCode.valueOf("TEST-CODE");
        assertEquals(code1, code2);
    }

    /**
     * Equals different code returns false.
     */
    @Test
    void equals_differentCode_returnsFalse() {
        CategoryCode code1 = CategoryCode.valueOf("TEST-CODE-1");
        CategoryCode code2 = CategoryCode.valueOf("TEST-CODE-2");
        assertNotEquals(code1, code2);
    }

    /**
     * Equals null object returns false.
     */
    @Test
    void equals_nullObject_returnsFalse() {
        CategoryCode code1 = CategoryCode.valueOf("TEST-CODE");
        assertNotEquals(code1, null);
    }

    /**
     * Equals different class returns false.
     */
    @Test
    void equals_differentClass_returnsFalse() {
        CategoryCode code1 = CategoryCode.valueOf("TEST-CODE");
        Object other = new Object();
        assertNotEquals(code1, other);
    }

    /**
     * Hash code same code same hash code.
     */
    @Test
    void hashCode_sameCode_sameHashCode() {
        CategoryCode code1 = CategoryCode.valueOf("TEST-CODE");
        CategoryCode code2 = CategoryCode.valueOf("TEST-CODE");
        assertEquals(code1.hashCode(), code2.hashCode());
    }

    /**
     * Hash code different code potentially different hash code.
     */
    @Test
    void hashCode_differentCode_potentiallyDifferentHashCode() {
        CategoryCode code1 = CategoryCode.valueOf("TEST-CODE-1");
        CategoryCode code2 = CategoryCode.valueOf("TEST-CODE-2");
        // This is not a strict requirement but generally true
        assertNotEquals(code1.hashCode(), code2.hashCode());
    }

    /**
     * To string returns code string.
     */
    @Test
    void toString_returnsCodeString() {
        String codeStr = "MY-CODE";
        CategoryCode categoryCode = CategoryCode.valueOf(codeStr);
        assertEquals(codeStr, categoryCode.toString());
    }

    /**
     * Compare to equal codes returns zero.
     */
    @Test
    void compareTo_equalCodes_returnsZero() {
        CategoryCode code1 = CategoryCode.valueOf("CODE-A");
        CategoryCode code2 = CategoryCode.valueOf("CODE-A");
        assertEquals(0, code1.compareTo(code2));
    }

    /**
     * Compare to first code smaller returns negative.
     */
    @Test
    void compareTo_firstCodeSmaller_returnsNegative() {
        CategoryCode code1 = CategoryCode.valueOf("CODE-A");
        CategoryCode code2 = CategoryCode.valueOf("CODE-B");
        assertTrue(code1.compareTo(code2) < 0);
    }

    /**
     * Compare to first code larger returns positive.
     */
    @Test
    void compareTo_firstCodeLarger_returnsPositive() {
        CategoryCode code1 = CategoryCode.valueOf("CODE-B");
        CategoryCode code2 = CategoryCode.valueOf("CODE-A");
        assertTrue(code1.compareTo(code2) > 0);
    }
}
