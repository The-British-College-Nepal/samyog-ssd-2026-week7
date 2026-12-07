#!/usr/bin/env bash
# Issue & PR Review Evaluator for SSD Week 7 Lab (Set & Map)

set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
REPO_ROOT="$(cd "$SCRIPT_DIR/../.." && pwd)"
STEP_FILE="$REPO_ROOT/.github/current_step.txt"
STEPS_DIR="$REPO_ROOT/.github/steps"
README_FILE="$REPO_ROOT/README.md"

cd "$REPO_ROOT"

git config user.name "github-actions[bot]"
git config user.email "github-actions[bot]@users.noreply.github.com"

CURRENT_STEP="0"
if [ -f "$STEP_FILE" ]; then
  CURRENT_STEP=$(cat "$STEP_FILE" | tr -d '[:space:]')
fi

BRANCH="${REF_NAME:-$(git rev-parse --abbrev-ref HEAD)}"

echo "============================================================"
echo "🤖 SSD Evaluator — Week 7 (Set & Map + PR Reviews)"
echo "   Step: $CURRENT_STEP | Branch: $BRANCH | Event: ${EVENT_NAME:-push}"
echo "============================================================"

find_open_issue() {
  local query="$1"
  gh issue list --state open --search "$query in:title" --json number -q '.[0].number' 2>/dev/null || echo ""
}

ensure_issue_created() {
  local title="$1"
  local body_file="$2"
  local existing
  existing=$(gh issue list --state all --search "$title in:title" --json number -q '.[0].number' 2>/dev/null || echo "")
  if [ -z "$existing" ]; then
    gh issue create --title "$title" --body-file "$body_file"
  fi
}

post_pr_checklist() {
  if [ "${EVENT_NAME:-}" = "pull_request" ] && [ -n "${PR_NUMBER:-}" ]; then
    gh pr comment "$PR_NUMBER" --body "### 🔍 Automated PR Code Review Checklist
Before merging this PR into \`main\`, verify:
- [ ] All JUnit 5 tests pass cleanly in CI.
- [ ] You inspected the **Files changed** tab for clean formatting and no unused imports.
- [ ] Commit message references the active Issue (e.g., \`Closes #...\`)." 2>/dev/null || true
  fi
}

advance_on_main() {
  local next_step="$1"
  local next_readme="$2"
  local commit_msg="$3"

  echo "$next_step" > "$STEP_FILE"
  cp "$next_readme" "$README_FILE"
  git add "$README_FILE" "$STEP_FILE"
  git commit -m "$commit_msg [skip ci]"
  git push origin main
}

if [ "$CURRENT_STEP" = "0" ]; then
  git checkout main || true
  ensure_issue_created "[Task 1] Implement EmailStore (HashSet)" "$STEPS_DIR/issue-1.md"
  advance_on_main "1" "$STEPS_DIR/step-1.md" "🤖 [Issue Lab] Open Task 1"
  exit 0
fi

if [ "$CURRENT_STEP" = "1" ]; then
  ISSUE_NUM=$(find_open_issue "[Task 1]")
  if mvn -B test -Dtest=Step1EmailStoreTest; then
    post_pr_checklist
    if [ "$BRANCH" = "main" ] && [ "${EVENT_NAME:-push}" != "pull_request" ]; then
      if [ -n "$ISSUE_NUM" ]; then
        gh issue comment "$ISSUE_NUM" --body "🎉 **Task 1 passed on \`main\`!** Closing Issue #$ISSUE_NUM and opening **Task 2**."
        gh issue close "$ISSUE_NUM"
      fi
      ensure_issue_created "[Task 2] Implement WordCounter (HashMap)" "$STEPS_DIR/issue-2.md"
      advance_on_main "2" "$STEPS_DIR/step-2.md" "🤖 [Issue Lab] Close Task 1 and open Task 2"
    elif [ -n "$ISSUE_NUM" ]; then
      gh issue comment "$ISSUE_NUM" --body "✅ **Task 1 tests passed on \`$BRANCH\`!** Open/merge your Pull Request into \`main\` to close this Issue."
    fi
  else
    [ -n "$ISSUE_NUM" ] && gh issue comment "$ISSUE_NUM" --body "❌ **Task 1 tests failed on \`$BRANCH\`.** Check \`EmailStore.java\` (`addEmail`, `hasEmail`, `displayEmails`)."
    exit 1
  fi

elif [ "$CURRENT_STEP" = "2" ]; then
  ISSUE_NUM=$(find_open_issue "[Task 2]")
  if mvn -B test -Dtest=Step1EmailStoreTest,Step2WordCounterTest; then
    post_pr_checklist
    if [ "$BRANCH" = "main" ] && [ "${EVENT_NAME:-push}" != "pull_request" ]; then
      if [ -n "$ISSUE_NUM" ]; then
        gh issue comment "$ISSUE_NUM" --body "🎉 **Task 2 passed on \`main\`!** Closing Issue #$ISSUE_NUM and opening **Task 3**."
        gh issue close "$ISSUE_NUM"
      fi
      ensure_issue_created "[Task 3] End-to-End Driver & Full Suite Verification" "$STEPS_DIR/issue-3.md"
      advance_on_main "3" "$STEPS_DIR/step-3.md" "🤖 [Issue Lab] Close Task 2 and open Task 3"
    elif [ -n "$ISSUE_NUM" ]; then
      gh issue comment "$ISSUE_NUM" --body "✅ **Task 2 tests passed on \`$BRANCH\`!** Open/merge your Pull Request into \`main\` to close this Issue."
    fi
  else
    [ -n "$ISSUE_NUM" ] && gh issue comment "$ISSUE_NUM" --body "❌ **Task 2 tests failed on \`$BRANCH\`.** Check \`WordCounter.java\` (`addWord`, `addSentence`, `outputResults`)."
    exit 1
  fi

elif [ "$CURRENT_STEP" = "3" ]; then
  ISSUE_NUM=$(find_open_issue "[Task 3]")
  if mvn -B test; then
    post_pr_checklist
    if [ "$BRANCH" = "main" ] && [ "${EVENT_NAME:-push}" != "pull_request" ]; then
      if [ -n "$ISSUE_NUM" ]; then
        gh issue comment "$ISSUE_NUM" --body "🏆 **All tests passed on \`main\`!** Week 7 Complete!"
        gh issue close "$ISSUE_NUM"
      fi
      advance_on_main "completed" "$STEPS_DIR/completed.md" "🤖 [Issue Lab] Complete Week 7 Lab"
    elif [ -n "$ISSUE_NUM" ]; then
      gh issue comment "$ISSUE_NUM" --body "✅ **Full suite passed on \`$BRANCH\`!** Merge your Pull Request into \`main\` to complete the lab."
    fi
  else
    [ -n "$ISSUE_NUM" ] && gh issue comment "$ISSUE_NUM" --body "❌ **Full test suite failed on \`$BRANCH\`.** Run \`mvn test\` locally."
    exit 1
  fi

else
  mvn -B test
fi
