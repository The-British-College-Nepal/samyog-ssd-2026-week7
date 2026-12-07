package furthercollections;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Unique Word counter using a HashMap.
 *
 * Task 2 (Issue #2):
 * Complete addWord(), addSentence(), and outputResults().
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class WordCounter {

    /**
     * Maps words to their occurrence count.
     */
    private final Map<String, Integer> wordMap = new HashMap<>();

    /**
     * Adds the given word to the occurrence count map.
     *
     * @param word the word to record
     */
    private void addWord(String word) {
        // TODO (Issue #2): Ignore null/empty words; increment existing count or put 1
        if (word == null || word.isEmpty()) {
            return;
        }
        wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
    }

    /**
     * Adds each word in the given sentence to the occurrence count map.
     *
     * @param sentence the input sentence
     */
    public void addSentence(String sentence) {
        // TODO (Issue #2): Split sentence on spaces (" ") and pass each word to addWord()
        if (sentence == null || sentence.isEmpty()) {
            return;
        }
        for (String word : sentence.split(" ")) {
            addWord(word);
        }
    }

    /**
     * Returns an unmodifiable view of the word frequency map.
     *
     * @return map of word -> count
     */
    public Map<String, Integer> getWordMap() {
        return Collections.unmodifiableMap(wordMap);
    }

    /**
     * Outputs the results of the word count to System.out.
     */
    public void outputResults() {
        // TODO (Issue #2): Print each entry as "<word> : <count>"
        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}