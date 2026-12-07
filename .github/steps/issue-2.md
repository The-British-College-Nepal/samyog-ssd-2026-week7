### 🎯 Objective
Implement [`WordCounter.java`](src/main/java/furthercollections/WordCounter.java) using `java.util.HashMap<String, Integer>` to count word frequencies.

---

### 📋 Acceptance Criteria
1. **`addWord(String word)`**
   - Ignore `null` or empty strings.
   - If `wordMap` already contains `word`, increment its count by `1`; otherwise insert `(word, 1)`.
2. **`addSentence(String sentence)`**
   - Guard against `null` or empty sentences.
   - Split `sentence` by spaces (`sentence.split(" ")`) and pass each token to `addWord()`.
3. **`outputResults()`**
   - Iterate over `wordMap.keySet()` (or `entrySet()`) and print `"<word> : <count>"` to `System.out`.

---

### 🌿 Git Skill Focus: Syncing Feature Branches with `main`
Because Issue #1 was merged into `main`, your local `main` is behind `origin/main`! Always sync before starting new work:
1. Sync `main` and create your Task 2 branch:
   ```bash
   git checkout main
   git pull origin main
   git checkout -b fix/issue-2-word-counter
   ```
   *(If you ever already started a branch and `main` moved ahead, run `git pull origin main` while on your feature branch to bring in teammates' updates!)*
2. Implement `WordCounter.java` and verify locally:
   ```bash
   mvn test -Dtest=Step1EmailStoreTest,Step2WordCounterTest
   ```
3. Commit, push, open a **Pull Request**, review `Files changed`, and merge into `main`!
