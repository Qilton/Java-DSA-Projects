# 12-Week Code-First Java Backend & Systems Roadmap (Month 1 Setup)

> **Note on plan length:** Your PDF is a **12-week (3-month)** roadmap, not 12 months. Days **1–28** cover **Month 1 (Weeks 1–4)**. (Month 2 is summarized for Weeks 5–8; Month 3 is not included in the 5-page PDF.)
> **PDF layout quirk:** On Page 2, the `Week 5` row from Month 2 was accidentally pasted inside Month 1 Week 1 — ignore it until Week 5.

---

## 1. Environment Setup (Arch Linux)

Right now, `java` / `javac` / `jstack` and IntelliJ IDEA are **not** installed system-wide (only an older `~/.jdks/jbr-17.0.14` runtime exists).

Install **Java 25 LTS** (verified in Arch `extra`) and **IntelliJ IDEA** (note: JetBrains merged Community + Ultimate into a unified product in `2025.3`, packaged on Arch as `intellij-idea-oss`):

```bash
sudo pacman -S jdk25-openjdk intellij-idea-oss
# Optional: also install Java 21 LTS if you want both
# sudo pacman -S jdk21-openjdk
# Switch active JDK anytime with:
archlinux-java status
```

Then run the check script in this workspace:

```bash
./scripts/setup-check.sh
```

### No-AI Ground Rules Setup
1. **IntelliJ IDEA (`intellij-idea-oss`)**: Do not enable JetBrains AI Assistant / Copilot / inline completion plugins. Keep standard LSP/IntelliJ completion only for imports and method signatures (`Settings > Editor > General > Inline Completion`).
2. **Code Quality Plugin (Day 7 & Day 28)**: Look for **SonarQube for IDE** in `Settings > Plugins` (JetBrains Marketplace) — *SonarLint* was rebranded to *SonarQube for IDE*.
3. **30-Minute Struggle Rule**: Use `dev.java`, JDK 25 Javadocs, stack traces, print debugging, and the IntelliJ debugger for at least 30 minutes before opening any chat tool.

---

## 2. Verified Resources & Corrections

| Resource in PDF | Status | Notes / Verified Replacement |
|---|---|---|
| **NeetCode 150** | Mostly Free (1 Paid) | **37 of 38** Month 1 problems are free on LeetCode. **Day 6 (`Encode and Decode Strings`, LC #271)** is LeetCode Premium — solve it free at [`neetcode.io/problems/string-encode-and-decode`](https://neetcode.io/problems/string-encode-and-decode) or [LintCode #659](https://www.lintcode.com/problem/659/). |
| **codingchallenges.fyi** | Mostly Matches (1 Missing) | Has dedicated challenges for [`wc`](https://codingchallenges.fyi/challenges/challenge-wc), [`cat`](https://codingchallenges.fyi/challenges/challenge-cat), [`grep`](https://codingchallenges.fyi/challenges/challenge-grep), and [`shell`](https://codingchallenges.fyi/challenges/challenge-shell). **No standalone `tail` challenge** — use [`head`](https://codingchallenges.fyi/challenges/challenge-head) + `man tail` as the spec for Day 6 (`Mini tail -n`). |
| **dev.java & Concurrency Docs** | Needs Supplement | `dev.java/learn/` emphasizes modern features like Virtual Threads (`dev.java/learn/api/virtual-threads/`). For Weeks 3–4 (`Thread`, `synchronized`, `wait()`/`notifyAll()`, `ReentrantLock`), pair it with [Oracle's Java Concurrency Tutorial](https://docs.oracle.com/javase/tutorial/essential/concurrency/) and [JDK 25 `java.util.concurrent` Javadoc](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/concurrent/package-summary.html). |
| **OSTEP (Three Easy Pieces)** | Free & Exact | Free chapter PDFs at [pages.cs.wisc.edu/~remzi/OSTEP/](https://pages.cs.wisc.edu/~remzi/OSTEP/). Week 2: **Ch. 5 (Process API)**. Week 3: **Ch. 26 (Concurrency Intro), Ch. 27 (Thread API), Ch. 28 (Locks)**. Week 4: **Ch. 30 (Condition Variables)**. |
| **Java ProcessBuilder Docs** | Verified | [JDK 25 `ProcessBuilder` Javadoc](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/ProcessBuilder.html) and [Core Libraries `ProcessBuilder` Guide](https://docs.oracle.com/en/java/javase/25/docs/core/process-builder.html). |
| **Baeldung Concurrency** | Free Articles | [Baeldung Java Concurrency Series](https://www.baeldung.com/java-concurrency), [`wait`/`notify` guide](https://www.baeldung.com/java-wait-notify), and [`java.util.concurrent.Locks` guide](https://www.baeldung.com/java-concurrent-locks) are free to read (ignore paid course banners). |
| **Beej's Guide (Month 2 / Week 5)** | Language Caveat | [Beej's Guide to Network Programming](https://beej.us/guide/bgnet/) is in **C** (POSIX sockets). Use it for TCP/socket concepts only, and map to Java's `ServerSocket` / `Socket` Javadocs. |

---

## 3. Workspace Layout

```text
java-roadmap/
├── README.md                          # This guide + 28-day tracker
├── JAVA_CHEATSHEET.md                 # Java syntax & API refresher (post-MOOC)
├── scripts/
│   ├── setup-check.sh                 # Verifies JDK, git, jstack, CLI baselines
│   └── gen-large-dataset.sh           # Generates 100MB+ text file for Day 6 & Day 20
├── data/large/                        # Ignored by git; holds generated large test files
├── track-a-dsa/                       # Daily 60-min DSA practice (Weeks 1–4)
│   ├── common/                        # Assert.java, ListNode.java
│   ├── week1_arrays_hashing/
│   ├── week2_two_pointers_sliding_window/
│   ├── week3_stacks/
│   └── week4_linked_lists_binary_search/
├── week-01-cli-tools/                 # Git repo 1: Mini cat, wc, grep, tail
├── week-02-process-shell/             # Git repo 2: ProcessBuilder runner & mysh>
├── week-03-concurrency-wordcount/     # Git repo 3: Race conditions & parallel wc
└── week-04-blocking-queue-logger/     # Git repo 4: MyBlockingQueue, Deadlock, Logger
```

---

## 4. Month 1: 28-Day Checklist

### Week 1: Java Detox, File I/O & Buffers (`week-01-cli-tools/`)
- [ ] **Day 1** — Track A: *Contains Duplicate*, *Valid Anagram* | Track B: `MiniCat` (`FileInputStream`, 1024-byte buffer, missing file handling)
- [ ] **Day 2** — Track A: *Two Sum*, *Group Anagrams* | Track B: `MiniWc` Part 1 (`BufferedReader`, bytes/lines/words vs `wc`)
- [ ] **Day 3** — Track A: *Top K Frequent Elements* | Track B: `MiniWc` Part 2 (`-l`, `-w`, `-c`, `System.in`)
- [ ] **Day 4** — Track A: *Product of Array Except Self* | Track B: `MiniGrep` Part 1 (line-by-line search + line numbers)
- [ ] **Day 5** — Track A: *Valid Sudoku* | Track B: `MiniGrep` Part 2 (`-i`, `-v`, multiple files)
- [ ] **Day 6** — Track A: *Encode and Decode Strings* (free on NeetCode.io / LintCode 659), *Longest Consecutive Sequence* | Track B: `MiniTail` (`-n` with fixed-size `ArrayDeque` ring buffer)
- [ ] **Day 7** — Track A: Re-solve 2 struggled problems | Track B: Refactor, run SonarQube for IDE, write README, push `week-01-cli-tools` to GitHub

### Week 2: OS Processes, Streams & Piping (`week-02-process-shell/`)
- [ ] **Day 8** — Track A: *Valid Palindrome*, *Two Sum II* | Track B: `ProcessRunner` (`ProcessBuilder`, stdout, exit code)
- [ ] **Day 9** — Track A: *3Sum* | Track B: Separate stdout & stderr capture, non-zero exit codes
- [ ] **Day 10** — Track A: *Container With Most Water* | Track B: `--timeout` using `waitFor(time, unit)` & `destroyForcibly()`
- [ ] **Day 11** — Track A: *Best Time to Buy and Sell Stock*, *Longest Substring Without Repeating Characters* | Track B: `MyShell` REPL (`mysh>`, `exit`, `cd`)
- [ ] **Day 12** — Track A: *Longest Repeating Character Replacement* | Track B: Output redirection (`>`) via `ProcessBuilder.Redirect`
- [ ] **Day 13** — Track A: *Permutation in String* | Track B: Piping (`|`) stdout of process 1 to stdin of process 2
- [ ] **Day 14** — Track A: Re-solve 2 Week 2 problems | Track B: Refactor, document OS child processes, push `week-02-process-shell`

### Week 3: Multithreading & Race Conditions (`week-03-concurrency-wordcount/`)
- [ ] **Day 15** — Track A: *Valid Parentheses*, *Min Stack* | Track B: Spawn 10 `Thread`s with random sleep, observe order
- [ ] **Day 16** — Track A: *Evaluate Reverse Polish Notation* | Track B: `RaceConditionLab` (10 threads × 100,000 increments on shared `int`)
- [ ] **Day 17** — Track A: *Generate Parentheses* | Track B: Fix 3 ways (`synchronized`, `ReentrantLock`, `AtomicInteger`) & benchmark
- [ ] **Day 18** — Track A: *Daily Temperatures* | Track B: `ParallelWordCounter` Part 1 (split folder across `N` threads)
- [ ] **Day 19** — Track A: *Car Fleet* | Track B: `ParallelWordCounter` Part 2 (merge word frequency maps via `ConcurrentHashMap.merge()`)
- [ ] **Day 20** — Track A: *Largest Rectangle in Histogram* (35m attempt + study) | Track B: Benchmark Week 1 `MiniWc` vs `ParallelWordCounter` on `data/large/` (100MB+)
- [ ] **Day 21** — Track A: Re-solve 2 Stack problems | Track B: Refactor & push `week-03-concurrency-wordcount`

### Week 4: Producer-Consumer, Deadlocks & Locks (`week-04-blocking-queue-logger/`)
- [ ] **Day 22** — Track A: *Reverse Linked List*, *Merge Two Sorted Lists* | Track B: `MyBlockingQueue<T>` (circular array, `synchronized`, `wait()`, `notifyAll()`)
- [ ] **Day 23** — Track A: *Linked List Cycle*, *Reorder List* | Track B: 3 producers + 3 consumers on `MyBlockingQueue`
- [ ] **Day 24** — Track A: *Remove Nth Node From End of List* | Track B: `DeadlockLab` (2 threads, 2 locks) + inspect with `jstack <pid>`
- [ ] **Day 25** — Track A: *Copy List with Random Pointer*, *Add Two Numbers* | Track B: Fix deadlock via strict lock ordering, then `ReentrantLock.tryLock(timeout, unit)`
- [ ] **Day 26** — Track A: *Find the Duplicate Number* | Track B: `LogAggregator` (workers enqueue, 1 writer flushes to disk)
- [ ] **Day 27** — Track A: *LRU Cache* | Track B: Graceful shutdown (poison pill or `shutdown()` flag flushing queued logs)
- [ ] **Day 28** — Track A: Timed 45-min mock (2 random Month 1 Mediums) | Track B: Review all 4 repos, run SonarQube for IDE, note hardest concepts
