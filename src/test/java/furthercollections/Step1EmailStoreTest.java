package furthercollections;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Issue #1: EmailStore (HashSet) Tests")
public class Step1EmailStoreTest {

    @Test
    @DisplayName("addEmail() adds unique emails and rejects duplicates")
    void testAddEmailUniqueness() {
        EmailStore store = new EmailStore();
        assertTrue(store.addEmail("alice@tbc.edu.np"));
        assertTrue(store.addEmail("bob@tbc.edu.np"));
        assertFalse(store.addEmail("alice@tbc.edu.np"), "Duplicate email must return false");
        assertEquals(2, store.getEmailAddresses().size());
    }

    @Test
    @DisplayName("addEmail() safely rejects null and blank emails")
    void testAddEmailDefensive() {
        EmailStore store = new EmailStore();
        assertFalse(store.addEmail(null));
        assertFalse(store.addEmail("   "));
        assertEquals(0, store.getEmailAddresses().size());
    }

    @Test
    @DisplayName("hasEmail() returns true for stored emails and false otherwise")
    void testHasEmail() {
        EmailStore store = new EmailStore();
        store.addEmail("sudan@tbc.edu.np");
        assertTrue(store.hasEmail("sudan@tbc.edu.np"));
        assertFalse(store.hasEmail("unknown@tbc.edu.np"));
    }

    @Test
    @DisplayName("displayEmails() prints stored email addresses")
    void testDisplayEmails() {
        EmailStore store = new EmailStore();
        store.addEmail("one@tbc.edu.np");
        store.addEmail("two@tbc.edu.np");

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(out));
            store.displayEmails();
        } finally {
            System.setOut(originalOut);
        }

        String printed = out.toString();
        assertTrue(printed.contains("one@tbc.edu.np"));
        assertTrue(printed.contains("two@tbc.edu.np"));
    }
}
