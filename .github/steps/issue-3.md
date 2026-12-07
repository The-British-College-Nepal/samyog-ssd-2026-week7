### 🎯 Objective
Verify end-to-end execution of `EmailStore` and `WordCounter` in [`Driver.java`](src/main/java/furthercollections/Driver.java) and pass the full JUnit 5 suite.

---

### 📋 Acceptance Criteria
1. Run `Driver.main()` and confirm it prints unique emails, `"Duplicate not added"`, `"Found existing email : test2@test.com"`, and word frequencies (`pancake : 2`).
2. Run the full Maven test suite:
   ```bash
   mvn test
   ```

---

### 🌿 Git Skill Focus: Final Sync & PR Merge
1. Sync `main` and branch:
   ```bash
   git checkout main
   git pull origin main
   git checkout -b chore/issue-3-verify-driver
   ```
2. Push and open your final **Pull Request** to `main`:
   ```bash
   git commit --allow-empty -m "chore: verify full Set and Map suite (Closes #3)"
   git push -u origin chore/issue-3-verify-driver
   ```
3. Merge the Pull Request to close Issue #3 and complete Week 7!
