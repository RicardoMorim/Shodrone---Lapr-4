package eapli.shodrone.figure.domain;

import eapli.shodrone.figure.domain.DSLCode;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DSLCodeTest {

    @Test
    void ensureDslCodeCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> DSLCode.valueOf(null));
    }

    @Test
    void ensureDslCodeCannotBeBlank() {
        assertThrows(IllegalArgumentException.class, () -> DSLCode.valueOf(" "));
        assertThrows(IllegalArgumentException.class, () -> DSLCode.valueOf(""));
    }

    @Test
    void ensureDslCodeMustBeAlphanumericWithUnderscoreOrHyphenAndSpaces() {
        assertThrows(IllegalArgumentException.class, () -> DSLCode.valueOf("Invalid!"));
        assertThrows(IllegalArgumentException.class, () -> DSLCode.valueOf("Invalid CODE~ ")); // Currently fails based on regex
    }


    @Test
    void ensureValidDslCodeIsAccepted() {
        String validCode = "Valid_DSL-Code123";
        DSLCode dslCode = DSLCode.valueOf(validCode);
        assertEquals(validCode, dslCode.code());

        String codeWithSpacesAllowedByRegex = "Valid Code With Spaces"; // Allowed by current regex
        DSLCode dslCodeWithSpaces = DSLCode.valueOf(codeWithSpacesAllowedByRegex);
        assertEquals(codeWithSpacesAllowedByRegex, dslCodeWithSpaces.code());
    }

    @Test
    void testToString() {
        String validCode = "TestToString123";
        DSLCode dslCode = DSLCode.valueOf(validCode);
        assertEquals(validCode, dslCode.toString());
    }

    @Test
    void testEqualsAndHashCode() {
        DSLCode code1 = DSLCode.valueOf("IdenticalCode_1");
        DSLCode code2 = DSLCode.valueOf("IdenticalCode_1");
        DSLCode code3 = DSLCode.valueOf("DifferentCode_2");

        assertEquals(code1, code2);
        assertNotEquals(code1, code3);
        assertEquals(code1.hashCode(), code2.hashCode());
        assertNotEquals(code1.hashCode(), code3.hashCode());

        assertNotEquals(code1, null);
        assertNotEquals(code1, new Object());
    }

    @Test
    void testEqualsWithSameInstance() {
        DSLCode code1 = DSLCode.valueOf("IdenticalCode_1");
        assertEquals(code1, code1);
    }


    @Test
    void testCompareTo() {
        DSLCode code1 = DSLCode.valueOf("CodeA");
        DSLCode code2 = DSLCode.valueOf("CodeB");
        DSLCode code3 = DSLCode.valueOf("CodeA");

        assertTrue(code1.compareTo(code2) < 0);
        assertTrue(code2.compareTo(code1) > 0);
        assertEquals(0, code1.compareTo(code3));
    }

    @Test
    void ensureJpaConstructorExists() {
        try {
            DSLCode.class.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            fail("JPA protected no-args constructor should exist and be accessible for reflection: " + e.getMessage());
        }
    }
}