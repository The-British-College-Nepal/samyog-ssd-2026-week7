package furthercollections;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Issue #3: Driver Integration & Full Suite Verification")
public class Step3DriverAndPRTest {

    @Test
    @DisplayName("Driver.main executes EmailStore and WordCounter end-to-end")
    void testDriverExecution() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(out));
            assertDoesNotThrow(() -> Driver.main(new String[]{}));
        } finally {
            System.setOut(originalOut);
        }

        String output = out.toString();
        assertTrue(output.contains("Duplicate not added"), "Driver must detect duplicate email");
        assertTrue(output.contains("Found existing email : test2@test.com"), "Driver must verify hasEmail");
        assertTrue(output.contains("pancake : 2"), "Driver word counter must count 'pancake' twice");
    }
}
