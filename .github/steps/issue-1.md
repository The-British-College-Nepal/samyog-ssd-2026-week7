### 🎯 Objective
Implement [`EmailStore.java`](src/main/java/furthercollections/EmailStore.java) using `java.util.HashSet<String>` to guarantee unique email storage.

---

### 📋 Acceptance Criteria
1. **`addEmail(String email)`**
   - Returns `false` if `email` is `null` or blank (`email.trim().isEmpty()`).
   - Otherwise calls `emailAddresses.add(email)` and returns the boolean result (`true` if newly added, `false` if duplicate).
2. **`hasEmail(String email)`**
   - Returns `true` if `emailAddresses.contains(email)`, else `false`.
3. **`displayEmails()`**
   - Iterates over `emailAddresses` and prints each email to `System.out`.

---

### 🌿 Git Skill Focus: Pull Request & Code Review
1. Create a feature branch for this issue:
   ```bash
   git checkout -b fix/issue-1-email-store
   ```
2. Implement `EmailStore.java` and verify locally:
   ```bash
   mvn test -Dtest=Step1EmailStoreTest
   ```
3. Commit and push your feature branch:
   ```bash
   git add src/main/java/furthercollections/EmailStore.java
   git commit -m "feat: implement HashSet-backed EmailStore (Closes #1)"
   git push -u origin fix/issue-1-email-store
   ```
4. **Open a Pull Request on GitHub:**
   - Go to **Pull requests $\rightarrow$ New pull request** (`base: main` $\leftarrow$ `compare: fix/issue-1-email-store`).
   - Open the **Files changed** tab and inspect your diff line-by-line (practice reviewing your own or a teammate's PR!).
   - Once GitHub Actions passes on the PR, click **Merge pull request** to close Issue #1 and open Issue #2!
