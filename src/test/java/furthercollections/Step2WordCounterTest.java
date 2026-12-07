package furthercollections;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Issue #2: WordCounter (HashMap) Tests")
public class Step2WordCounterTest {

    @Test
    @DisplayName("addSentence() counts word occurrences accurately")
    void testAddSentenceCounts() {
        WordCounter wc = new WordCounter();
        wc.addSentence("java sets maps java lists sets java");

        Map<String, Integer> map = wc.getWordMap();
        assertEquals(3, map.get("java"));
        assertEquals(2, map.get("sets"));
        assertEquals(1, map.get("maps"));
        assertEquals(1, map.get("lists"));
        assertEquals(4, map.size());
    }

    @Test
    @DisplayName("addSentence() handles null or empty input safely")
    void testAddSentenceDefensive() {
        WordCounter wc = new WordCounter();
        assertDoesNotThrow(() -> wc.addSentence(null));
        assertDoesNotThrow(() -> wc.addSentence(""));
        assertTrue(wc.getWordMap().isEmpty());
    }

    @Test
    @DisplayName("outputResults() prints each word and its frequency")
    void testOutputResults() {
        WordCounter wc = new WordCounter();
        wc.addSentence("hello world hello");

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(out));
            wc.outputResults();
        } finally {
            System.setOut(originalOut);
        }

        String output = out.toString();
        assertTrue(output.contains("hello : 2"), "Should print 'hello : 2'");
        assertTrue(output.contains("world : 1"), "Should print 'world : 1'");
    }
}
