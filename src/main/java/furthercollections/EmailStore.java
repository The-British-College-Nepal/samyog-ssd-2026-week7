package furthercollections;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * An email storage class using a Set to guarantee uniqueness.
 *
 * Task 1 (Issue #1):
 * Complete addEmail(), hasEmail(), and displayEmails().
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class EmailStore {

    /**
     * A Set of unique email addresses.
     */
    private final Set<String> emailAddresses = new HashSet<>();

    /**
     * Adds the given email to the store.
     *
     * @param email the email address to be added
     * @return true if the email was added, false if duplicate or null/blank
     */
    public boolean addEmail(String email) {
        // TODO (Issue #1): Return false if email is null or blank; otherwise add to emailAddresses
        return false;
    }

    /**
     * Checks if the given email address is currently stored.
     *
     * @param email the email address to be checked
     * @return true if the email address is present, else false
     */
    public boolean hasEmail(String email) {
        // TODO (Issue #1): Return whether emailAddresses contains the given email
        return false;
    }

    /**
     * Returns an unmodifiable view of stored email addresses.
     *
     * @return set of stored emails
     */
    public Set<String> getEmailAddresses() {
        return Collections.unmodifiableSet(emailAddresses);
    }

    /**
     * Displays all of the stored emails to System.out.
     */
    public void displayEmails() {
        System.out.println("\nStored email addresses :\n----------------------\n");
        // TODO (Issue #1): Iterate over emailAddresses and print each email
    }
}
