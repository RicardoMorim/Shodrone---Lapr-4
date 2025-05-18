package eapli.shodrone.figurecategory.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CategoryCodeTest {

    @Test
    void valueOf_validCode_createsInstance() {
        String validCode = "VALID-CODE-123";
        CategoryCode categoryCode = CategoryCode.valueOf(validCode);
        assertNotNull(categoryCode);
        assertEquals(validCode, categoryCode.toString());
    }

    @Test
    void valueOf_validCodeMinLength_createsInstance() {
        String validCode = "ABC";
        CategoryCode categoryCode = CategoryCode.valueOf(validCode);
        assertNotNull(categoryCode);
        assertEquals(validCode, categoryCode.toString());
    }

    @Test
    void valueOf_validCodeMaxLength_createsInstance() {
        String validCode = "THIS-IS-A-VALID-CODE"; // 20 chars
        CategoryCode categoryCode = CategoryCode.valueOf(validCode);
        assertNotNull(categoryCode);
        assertEquals(validCode, categoryCode.toString());
    }

    @Test
    void valueOf_nullCode_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryCode.valueOf(null));
    }

    @Test
    void valueOf_emptyCode_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryCode.valueOf(""));
    }

    @Test
    void valueOf_codeTooShort_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryCode.valueOf("AB"));
    }

    @Test
    void valueOf_codeTooLong_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryCode.valueOf("THIS-CODE-IS-WAY-TOO-LONG"));
    }

    @Test
    void valueOf_codeWithLowercase_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryCode.valueOf("invalid-code"));
    }

    @Test
    void valueOf_codeWithInvalidChars_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> CategoryCode.valueOf("CODE_WITH_UNDERSCORE"));
        assertThrows(IllegalArgumentException.class, () -> CategoryCode.valueOf("CODE!@#"));
    }

    @Test
    void equals_sameCode_returnsTrue() {
        CategoryCode code1 = CategoryCode.valueOf("TEST-CODE");
        CategoryCode code2 = CategoryCode.valueOf("TEST-CODE");
        assertEquals(code1, code2);
    }

    @Test
    void equals_differentCode_returnsFalse() {
        CategoryCode code1 = CategoryCode.valueOf("TEST-CODE-1");
        CategoryCode code2 = CategoryCode.valueOf("TEST-CODE-2");
        assertNotEquals(code1, code2);
    }

    @Test
    void equals_nullObject_returnsFalse() {
        CategoryCode code1 = CategoryCode.valueOf("TEST-CODE");
        assertNotEquals(code1, null);
    }

    @Test
    void equals_differentClass_returnsFalse() {
        CategoryCode code1 = CategoryCode.valueOf("TEST-CODE");
        Object other = new Object();
        assertNotEquals(code1, other);
    }
    
    @Test
    void hashCode_sameCode_sameHashCode() {
        CategoryCode code1 = CategoryCode.valueOf("TEST-CODE");
        CategoryCode code2 = CategoryCode.valueOf("TEST-CODE");
        assertEquals(code1.hashCode(), code2.hashCode());
    }

    @Test
    void hashCode_differentCode_potentiallyDifferentHashCode() {
        CategoryCode code1 = CategoryCode.valueOf("TEST-CODE-1");
        CategoryCode code2 = CategoryCode.valueOf("TEST-CODE-2");
        // This is not a strict requirement but generally true
        assertNotEquals(code1.hashCode(), code2.hashCode());
    }

    @Test
    void toString_returnsCodeString() {
        String codeStr = "MY-CODE";
        CategoryCode categoryCode = CategoryCode.valueOf(codeStr);
        assertEquals(codeStr, categoryCode.toString());
    }

    @Test
    void compareTo_equalCodes_returnsZero() {
        CategoryCode code1 = CategoryCode.valueOf("CODE-A");
        CategoryCode code2 = CategoryCode.valueOf("CODE-A");
        assertEquals(0, code1.compareTo(code2));
    }

    @Test
    void compareTo_firstCodeSmaller_returnsNegative() {
        CategoryCode code1 = CategoryCode.valueOf("CODE-A");
        CategoryCode code2 = CategoryCode.valueOf("CODE-B");
        assertTrue(code1.compareTo(code2) < 0);
    }

    @Test
    void compareTo_firstCodeLarger_returnsPositive() {
        CategoryCode code1 = CategoryCode.valueOf("CODE-B");
        CategoryCode code2 = CategoryCode.valueOf("CODE-A");
        assertTrue(code1.compareTo(code2) > 0);
    }
}
