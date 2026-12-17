# 12-Week Code-First Java Backend & Systems Roadmap (Summer Internship Edition)

Tailored around your schedule:
- **Month 1 (Dec 12 → mid-Jan):** ~2.5 hrs/day (`60m` Track A + `90m` Track B). Pause cleanly during end-sem exam week and resume right from the next day.
- **Months 2–3 (mid-Jan onwards, post-exams):** Scale up to **3–3.5 hrs/day** to give Month 2 systems builds, raw SQL, DSA speed, and the Spring Boot capstone proper breathing room.
- **Summer Internship Target:** Start applying right after **Day 56 (Mini Redis v1.0)** instead of waiting until Day 83, and slot a **3–4 day TypeScript polish sprint** after Day 56 (or in Week 12).

---

## 1. Environment & No-AI Ground Rules (Arch Linux)

- **Installed & verified:** `jdk25-openjdk` (`java`, `javac`, `jstack`, `jps`), `intellij-idea-oss` (`/usr/bin/idea`), `git`, `wc`, `cat`, `grep`.
- **Check environment anytime:** `./scripts/setup-check.sh`
- **IntelliJ Ground Rules:**
  1. Keep AI inline autocomplete disabled (`Settings > Editor > General > Inline Completion`). Use standard LSP completion only for imports/signatures.
  2. **30-Minute Struggle Rule:** Use `dev.java`, JDK 25 Javadocs, stack traces, print debugging, and the IntelliJ debugger for at least 30 minutes before asking any chat tool.
  3. **Code Quality Plugin:** Install **SonarQube for IDE** (`Settings > Plugins` — formerly *SonarLint*) for Day 7 & Day 28 cleanups.

---

## 2. Verified Resources & Corrections

| Resource | Status | Notes / Direct Link |
|---|---|---|
| **NeetCode 150** | Mostly Free (1 Paid in M1) | Day 6 (*Encode and Decode Strings*, LC #271) is LeetCode Premium — solve free on [neetcode.io](https://neetcode.io/problems/string-encode-and-decode) or [LintCode #659](https://www.lintcode.com/problem/659/). |
| **codingchallenges.fyi** | Verified | [`wc`](https://codingchallenges.fyi/challenges/challenge-wc), [`cat`](https://codingchallenges.fyi/challenges/challenge-cat), [`grep`](https://codingchallenges.fyi/challenges/challenge-grep), [`head`](https://codingchallenges.fyi/challenges/challenge-head), [`shell`](https://codingchallenges.fyi/challenges/challenge-shell), [`redis`](https://codingchallenges.fyi/challenges/challenge-redis). Use `head` + `man tail` for Day 6 `MiniTail`. |
| **Java Concurrency & Process Docs** | Supplemented | Pair `dev.java` with [Oracle's Concurrency Tutorial](https://docs.oracle.com/javase/tutorial/essential/concurrency/), [JDK 25 `java.util.concurrent`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/concurrent/package-summary.html), [`ProcessBuilder` Javadoc](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/ProcessBuilder.html), and [Baeldung Concurrency](https://www.baeldung.com/java-concurrency). |
| **OSTEP (Three Easy Pieces)** | Free PDFs | [pages.cs.wisc.edu/~remzi/OSTEP/](https://pages.cs.wisc.edu/~remzi/OSTEP/) — Ch. 5 (Process API), Ch. 26–28 (Threads & Locks), Ch. 30 (Condition Variables). |
| **Month 2 Networking & Redis** | Verified | [Beej's Guide](https://beej.us/guide/bgnet/) (concepts only — C to `java.net.ServerSocket`/`Socket`), [MDN HTTP/1.1](https://developer.mozilla.org/en-US/docs/Web/HTTP), [Redis RESP Spec](https://redis.io/docs/latest/develop/reference/protocol-spec/), [Redis Persistence](https://redis.io/docs/latest/operate/oss_and_stack/management/persistence/). |
| **Month 3 Spring, Postgres & SQL** | Verified + SQL Added | [spring.io/guides](https://spring.io/guides), [PostgreSQL Docs](https://www.postgresql.org/docs/), [Vlad Mihalcea (JPA/Hibernate)](https://vladmihalcea.com/blog/), and **raw SQL drills** ([LeetCode SQL 50](https://leetcode.com/studyplan/top-sql-50/)). |

---

## 3. Workspace Layout

```text
java-roadmap/
├── README.md                          # Master 12-week tracker (this file)
├── JAVA_CHEATSHEET.md                 # Java syntax & API refresher
├── scripts/
│   ├── setup-check.sh                 # Verifies JDK, git, jstack, CLI baselines
│   └── gen-large-dataset.sh           # Generates ~110 MB corpus in data/large/
├── data/large/                        # Gitignored large files for Day 6 & Day 20
├── track-a-dsa/                       # Daily DSA & LLD coding in Java
├── week-01-cli-tools/                 # Git repo 1: Mini cat, wc, grep, head/tail
├── week-02-process-shell/             # Git repo 2: ProcessBuilder runner & mysh>
├── week-03-concurrency-wordcount/     # Git repo 3: Race conditions & parallel wc
└── week-04-blocking-queue-logger/     # Git repo 4: MyBlockingQueue, Deadlock, Logger
```

---

## 4. Month 1: Core Java Detox & OS Primitives (Weeks 1–4)

> **Adjustment:** The original PDF missed **Binary Search** in Week 4's day-by-day rows even though the Week 4 header asked for it. 4 core Binary Search problems (including *Binary Search on Answer*) are added in Week 4 below.

### Week 1: Java Detox, File I/O & Buffers (`week-01-cli-tools/`)
- [x] **Day 1** — Track A: *Contains Duplicate*, *Valid Anagram* | Track B: `MiniCat` (`FileInputStream`, 1024-byte buffer, stderr + exit 1)
- [x] **Day 2** — Track A: *Two Sum*, *Group Anagrams* | Track B: `MiniWc` Part 1 (`byte[]` single-pass line/word/byte count vs `wc`)
- [x] **Day 3** — Track A: *Top K Frequent Elements* | Track B: `MiniWc` Part 2 (`InputStream` refactor, `System.in`, `-l`, `-w`, `-c`)
- [x] **Day 4** — Track A: *Product of Array Except Self* | Track B: `MiniGrep` Part 1 (`BufferedReader`, line numbers)
- [x] **Day 5** — Track A: *Valid Sudoku* | Track B: `MiniGrep` Part 2 (`-i`, `-v`, multiple files; *optional: `-c` count & `Files.walk`*)
- [ ] **Day 6** — Track A: *Encode and Decode Strings* (free on NeetCode.io / LintCode 659), *Longest Consecutive Sequence* | Track B: `MiniHead` / `MiniTail` (`-n` with fixed-size `ArrayDeque` ring buffer so large files never load into RAM)
- [ ] **Day 7** — Track A: Re-solve 2 struggled Arrays & Hashing problems from scratch | Track B: Clean up Week 1 CLI tools (prefix multi-file `MiniGrep`, empty-file edge cases), run **SonarQube for IDE**, write README, push `week-01-cli-tools`

### Week 2: OS Processes, Streams & Piping (`week-02-process-shell/`)
- [ ] **Day 8** — Track A: *Valid Palindrome*, *Two Sum II* | Track B: `ProcessRunner` (`ProcessBuilder`, stdout, exit code)
- [ ] **Day 9** — Track A: *3Sum* | Track B: Separate stdout & stderr capture (concurrent drain), non-zero exit codes
- [ ] **Day 10** — Track A: *Container With Most Water* | Track B: `--timeout` via `waitFor(time, unit)` & `destroyForcibly()`
- [ ] **Day 11** — Track A: *Best Time to Buy and Sell Stock*, *Longest Substring Without Repeating Characters* | Track B: `MyShell` REPL (`mysh>`, `exit`, `cd`)
- [ ] **Day 12** — Track A: *Longest Repeating Character Replacement* | Track B: Output redirection (`>`) via `ProcessBuilder.Redirect`
- [ ] **Day 13** — Track A: *Permutation in String* | Track B: Piping (`|`) stdout of process 1 to stdin of process 2
- [ ] **Day 14** — Track A: Re-solve 2 Two Pointers / Sliding Window problems | Track B: Refactor, document OS child processes, push `week-02-process-shell`

### Week 3: Multithreading & Race Conditions (`week-03-concurrency-wordcount/`)
- [ ] **Day 15** — Track A: *Valid Parentheses*, *Min Stack* | Track B: Spawn 10 `Thread`s with random sleep, observe scheduling order
- [ ] **Day 16** — Track A: *Evaluate Reverse Polish Notation* | Track B: `RaceConditionLab` (10 threads × 100,000 increments on shared `int`)
- [ ] **Day 17** — Track A: *Generate Parentheses* | Track B: Fix 3 ways (`synchronized`, `ReentrantLock`, `AtomicInteger`) & benchmark
- [ ] **Day 18** — Track A: *Daily Temperatures* | Track B: `ParallelWordCounter` Part 1 (split folder across `N` worker threads)
- [ ] **Day 19** — Track A: *Car Fleet* | Track B: `ParallelWordCounter` Part 2 (merge frequency maps via `ConcurrentHashMap.merge()`)
- [ ] **Day 20** — Track A: *Largest Rectangle in Histogram* (35m attempt + study) | Track B: Benchmark Week 1 `MiniWc` vs `ParallelWordCounter` on `data/large/` (`./scripts/gen-large-dataset.sh`)
- [ ] **Day 21** — Track A: Re-solve 2 Stack problems from scratch | Track B: Refactor & push `week-03-concurrency-wordcount`

### Week 4: Producer-Consumer, Deadlocks, Locks & Binary Search (`week-04-blocking-queue-logger/`)
- [ ] **Day 22** — Track A: *Reverse Linked List*, *Merge Two Sorted Lists*, *Binary Search* | Track B: `MyBlockingQueue<T>` (circular array, `synchronized`, `wait()`, `notifyAll()`)
- [ ] **Day 23** — Track A: *Linked List Cycle*, *Reorder List*, *Search in Rotated Sorted Array* | Track B: 3 producers + 3 consumers on `MyBlockingQueue`
- [ ] **Day 24** — Track A: *Remove Nth Node From End of List*, *Koko Eating Bananas* (BS on Answer) | Track B: `DeadlockLab` (2 threads, 2 locks) + inspect with `jstack <pid>`
- [ ] **Day 25** — Track A: *Copy List with Random Pointer*, *Add Two Numbers* | Track B: Fix deadlock via strict lock ordering, then `ReentrantLock.tryLock(timeout, unit)`
- [ ] **Day 26** — Track A: *Find the Duplicate Number*, *Find Minimum in Rotated Sorted Array* | Track B: `LogAggregator` (workers enqueue, 1 writer flushes to disk)
- [ ] **Day 27** — Track A: *LRU Cache* (crucial backend interview problem) | Track B: Graceful shutdown (poison pill or `shutdown()` flag flushing queued logs)
- [ ] **Day 28** — Track A: Timed 45-min mock (2 random Month 1 Mediums) | Track B: Review all 4 repos, run SonarQube for IDE, note hardest concepts

---

## 5. Month 2: Networking & Concurrency in Raw Java (Weeks 5–8, ~2.5–3 hrs/day)

> **Post-exam ramp:** With end-sems done around mid-Jan, stretch Track B to **105–120 min/day** whenever needed (especially Week 6 HTTP/1.1 & Weeks 7–8 Mini Redis).
> **DSA Adjustment:** Added **Backtracking** in Week 6/8 alongside Heaps/Tries/DP so internship OA coverage has no gaps.

### Week 5: Raw TCP Sockets & Thread Pools
- [ ] **Day 29** — Track A: *Invert Binary Tree*, *Max Depth of Binary Tree* | Track B: Single-threaded TCP Echo Server (`ServerSocket` on `8080`, test with `nc`)
- [ ] **Day 30** — Track A: *Diameter of Binary Tree*, *Balanced Binary Tree* | Track B: Blocking trap demo (2 concurrent `nc` clients)
- [ ] **Day 31** — Track A: *Same Tree*, *Subtree of Another Tree* | Track B: Thread-per-connection server
- [ ] **Day 32** — Track A: *Lowest Common Ancestor of a BST* | Track B: Custom fixed-size Thread Pool reusing Day 22 `MyBlockingQueue`
- [ ] **Day 33** — Track A: *Binary Tree Level Order Traversal* | Track B: `setSoTimeout()`, EOF / `SocketException` clean disconnect handling
- [ ] **Day 34** — Track A: *Validate BST*, *Kth Smallest Element in a BST* | Track B: Multi-client TCP Chat Room (thread-safe client registry + broadcast)
- [ ] **Day 35** — Track A: Re-solve 2 Tree problems iteratively | Track B: Refactor, document `accept()`/sockets/thread pools, push to GitHub

### Week 6: Raw HTTP/1.1 Server from Scratch
- [ ] **Day 36** — Track A: *Kth Largest Element in a Stream*, *Last Stone Weight* | Track B: HTTP request-line parser (`\r\n`, method, path, version; test `curl -v`)
- [ ] **Day 37** — Track A: *K Closest Points to Origin*, *Subsets* (Backtracking) | Track B: Headers (`Map<String, String>`) & valid `HTTP/1.1 200 OK` + `Content-Length`
- [ ] **Day 38** — Track A: *Kth Largest Element in an Array* | Track B: Path routing (`/`, `/echo/{str}`, `/user-agent`) + `404` / `405`
- [ ] **Day 39** — Track A: *Task Scheduler*, *Combination Sum* (Backtracking) | Track B: Static file server (`Content-Type`, path traversal guard against `../../`)
- [ ] **Day 40** — Track A: *Implement Trie* | Track B: `POST /files/{name}` reading exact `Content-Length` body bytes (`201 Created`)
- [ ] **Day 41** — Track A: *Design Add and Search Words* | Track B: HTTP Keep-Alive loop on persistent socket + thread pool concurrency
- [ ] **Day 42** — Track A: Re-solve 2 Heap/Trie/Backtracking problems | Track B: Refactor, test concurrent `curl`/browser requests, push to GitHub

### Week 7: Mini Redis Clone (Part 1 — Protocol & Core Store)
- [ ] **Day 43** — Track A: *Number of Islands*, *Clone Graph* | Track B: RESP parser Part 1 (Simple Strings `+`, Errors `-`, Integers `:`)
- [ ] **Day 44** — Track A: *Max Area of Island*, *Pacific Atlantic Water Flow* | Track B: RESP parser Part 2 (Bulk Strings `$`, Arrays `*`, respond `PING` → `+PONG\r\n`)
- [ ] **Day 45** — Track A: *Rotting Oranges*, *Permutations* (Backtracking) | Track B: Command router (`ECHO`, `SET`, `GET`, `DEL` backed by `ConcurrentHashMap`; test with `redis-cli`)
- [ ] **Day 46** — Track A: *Course Schedule* | Track B: Passive TTL (`SET key val PX ms` + lazy eviction on `GET`)
- [ ] **Day 47** — Track A: *Course Schedule II* | Track B: Active expiry sweeper (`ScheduledExecutorService`)
- [ ] **Day 48** — Track A: *Number of Connected Components* / *Redundant Connection* | Track B: Atomic `INCR` (`compute()`) & lists (`LPUSH`, `RPOP`, `LRANGE`)
- [ ] **Day 49** — Track A: Re-solve 2 Graph problems from scratch | Track B: Concurrent RESP framing integration test suite

### Week 8: Mini Redis Clone (Part 2 — Persistence, Benchmarks & First Applications)
- [ ] **Day 50** — Track A: *Climbing Stairs*, *House Robber* | Track B: AOF persistence write path (append mutating RESP commands to disk)
- [ ] **Day 51** — Track A: *House Robber II*, *Coin Change* | Track B: Crash recovery (replay AOF log through RESP parser on startup)
- [ ] **Day 52** — Track A: *Longest Increasing Subsequence*, *Word Search* (Backtracking) | Track B: JVM shutdown hook (stop accept, flush AOF, close sockets)
- [ ] **Day 53** — Track A: *Word Break* | Track B: Benchmark ops/sec & p99 latency (`redis-benchmark` or multi-threaded Java client)
- [ ] **Day 54** — Track A: *Merge Intervals*, *Insert Interval* | Track B: Profile & fix 1 bottleneck (e.g., per-write `fsync` vs buffered flush), measure speedup
- [ ] **Day 55** — Track A: *Non-overlapping Intervals* | Track B: Resume-grade README (architecture diagram, commands, benchmark numbers)
- [ ] **Day 56** — **Month 2 Checkpoint:** 45-min timed DSA mock (1 Graph + 1 DP Medium) | Tag `v1.0` of Mini Redis, **update your resume with Mini Redis + Month 1–2 repos, and start summer internship applications!**

---

## 5.5 TypeScript Polish Bridge (3–4 Days, Optional Timing)

Slot **3–4 days right after Day 56** (before starting Spring Boot—or split into Week 12) so TypeScript stays fresh without polluting your Java muscle memory:
- [ ] **TS-1:** Strict TS types, narrowing, generics, `Record`/`Partial`/`Pick`, `unknown` vs `any`, `async/await` error handling
- [ ] **TS-2:** Solve 2 LeetCode Mediums in TypeScript (to verify syntax recall without AI) + review any TS project already on your resume
- [ ] **TS-3:** Quick build/debug pass on your resume's TS stack (Node/Express/Next/React API routes & strict `tsc --noEmit`)

---

## 6. Month 3: Spring Boot, PostgreSQL, SQL & Interview Readiness (Weeks 9–12, ~3 hrs/day)

> **Adjustments for Summer Internships:**
> 1. **Keep DSA speed hot in Weeks 9–10:** Don't pause DSA for 2 straight weeks—keep **3–4 timed DSA Mediums/week** alongside LLD Machine Coding.
> 2. **Add Raw SQL drills in Weeks 10–12:** Practice writing `JOIN`, `GROUP BY`/`HAVING`, subqueries/CTEs, and window functions (`ROW_NUMBER`, `RANK`) by hand for OAs/screens.
> 3. **Scope Week 11 realistically (7–10 days):** Lock in Flyway + core CRUD + Postgres pessimistic locking + idempotency + Redis + `wrk`/`k6` load test first; keep JWT/OpenAPI lightweight if tight on time.

### Week 9: Spring Boot Core, REST APIs, LLD & Timed DSA
- [ ] **Day 57** — Track A: LLD Parking Lot Part 1 + *1 timed DSA Medium (30m)* | Track B: `start.spring.io` Controller → Service → Repository (constructor DI)
- [ ] **Day 58** — Track A: LLD Parking Lot Part 2 (concurrency-safe spot assignment) | Track B: `record` DTOs & `@Valid` (Jakarta Validation)
- [ ] **Day 59** — Track A: LLD Logging Framework + *1 timed DSA Medium (30m)* | Track B: Global `@RestControllerAdvice` returning RFC 7807 `ProblemDetail`
- [ ] **Day 60** — Track A: LLD Notification Service (Strategy + Observer) | Track B: `@ConfigurationProperties`, `dev`/`prod` YAML profiles, Actuator
- [ ] **Day 61** — Track A: *2 Timed DSA Mediums* (Arrays/Sliding Window/Stacks) | Track B: JUnit 5 + Mockito service tests & `@WebMvcTest` controller slice tests
- [ ] **Day 62** — Track A: *2 Timed DSA Mediums* (Trees/Graphs) | Track B: `OncePerRequestFilter` latency logging + correlation ID
- [ ] **Day 63** — Track A: Refactor Parking Lot SOLID boundaries | Track B: Push Spring Boot starter template & review bean lifecycle

### Week 10: PostgreSQL, JPA/Hibernate, Locking & Raw SQL
- [ ] **Day 64** — Track A: LLD Rate Limiter Part 1 (Token Bucket) + *1 timed DSA Medium* | Track B: Postgres + Docker Compose + Flyway migrations (never `ddl-auto=update`)
- [ ] **Day 65** — Track A: LLD Rate Limiter Part 2 (Sliding Window) | Track B: JPA `@OneToMany`/`@ManyToOne`, SQL logging + **25m Raw SQL (`JOIN` + `GROUP BY`)**
- [ ] **Day 66** — Track A: LLD Splitwise Part 1 + *1 timed DSA Medium* | Track B: Trigger N+1 query bug and fix via `JOIN FETCH` & `@EntityGraph`
- [ ] **Day 67** — Track A: LLD Splitwise Part 2 | Track B: `@Transactional` propagation, rollback rules, self-invocation proxy pitfall + **25m Raw SQL (Subqueries/CTEs)**
- [ ] **Day 68** — Track A: LLD In-Memory Cache (LRU/LFU + TTL) + *1 timed DSA Medium* | Track B: Optimistic (`@Version`) vs Pessimistic (`SELECT ... FOR UPDATE`) locking under concurrent writes
- [ ] **Day 69** — Track A: *2 Timed DSA Mediums* (Binary Search / Heaps / Backtracking) | Track B: Seed 100k rows, `EXPLAIN ANALYZE`, add B-Tree/composite index + **25m Raw SQL (Window functions)**
- [ ] **Day 70** — Track A: Review Rate Limiter & Splitwise edge cases | Track B: Repository concurrency integration tests against real Postgres (Testcontainers/Docker)

### Week 11: Production Capstone Build (7–10 Days)
Build **one** production backend: **Concurrent Ticket Booking System** *(zero double-bookings under load)* **or** **Rate-Limited URL Shortener**.
- [ ] **Day 71** — Track A: 1 Timed DSA Medium (30m) | Track B: Flyway schema, entities, core API contract (OpenAPI optional)
- [ ] **Day 72** — Track A: 1 Timed DSA Medium (30m) | Track B: Core CRUD, validation, lightweight API-key/JWT auth (Spring Security)
- [ ] **Day 73** — Track A: 1 Timed DSA Medium (30m) | Track B: Critical path (pessimistic lock seat reservation + expiry OR atomic rate limit + short ID)
- [ ] **Day 74** — Track A: 1 Timed DSA Medium (30m) | Track B: Spring Data Redis (hot reads / short-lived holds / rate counters)
- [ ] **Day 75** — Track A: 1 Timed DSA Medium (30m) | Track B: Idempotency keys on mutating `POST` endpoints + clean error handling
- [ ] **Day 76** — Track A: 1 Timed DSA Medium (30m) | Track B: Docker Compose (app + Postgres + Redis) + `wrk`/`k6` load test (100+ concurrent users)
- [ ] **Day 77** — Track A: Re-solve missed Mediums | Track B: Verify 0 double-bookings in Postgres, record p95/throughput metrics, write README

### Week 12: Interview Readiness, System Design, SQL & Mocks
- [ ] **Day 78** — Track A: **DSA Mock #1** (2 Mediums, 45m, zero hints) | Track B: JVM internals (GC, `volatile`, happens-before, `HashMap`/`ConcurrentHashMap`)
- [ ] **Day 79** — Track A: **LLD Mock #1** (90m: Elevator or Ride-Sharing) | Track B: DB & SQL review (ACID isolation levels, MVCC, B-Tree indexes) + 2 timed SQL Mediums
- [ ] **Day 80** — Track A: **DSA Mock #2** (2 Mediums, 45m: Graphs/DP/Backtracking) | Track B: Networking & OS review (TCP 3-way handshake, HTTP/1.1 vs HTTP/2, threads vs processes, deadlocks using your M1–M2 code)
- [ ] **Day 81** — Track A: **LLD Mock #2** (90m: Vending Machine or Pub-Sub) | Track B: 3-min architecture & trade-off pitches for Mini Redis + Spring Boot Capstone
- [ ] **Day 82** — Track A: Re-solve top 3 hardest DSA problems | Track B: Final GitHub pin/polish (`CLI/OS`, `Mini Redis`, `Spring Boot Capstone`) + final resume update
- [ ] **Day 83** — Track A: **Final Mock** (1 DSA Medium + 1 short LLD/SQL discussion) | Track B: Ongoing applications, referrals, & coding-challenge follow-ups
- [ ] **Day 84** — Rest, retro, and interview execution!
