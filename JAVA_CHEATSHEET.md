# Java Syntax & Systems Cheatsheet (Post-MOOC.fi Refresher)

Written for jumping straight back into raw Java (JDK 21/25) after a year away. No magic frameworks—just the exact syntax, collections, I/O, processes, and concurrency primitives used in Month 1.

---

## 1. Program Entry, Primitives & Strings

```java
public class App {
    public static void main(String[] args) {
        // args[0], args[1]... are CLI arguments (unlike C, args[0] is NOT the program name)
        System.out.println("Args count: " + args.length);
    }
}
```
*(In Java 25, instance `main()` / compact source files exist via JEP 512, but stick to classic `public static void main(String[] args)` for interviews & multi-file repos.)*

### Primitives vs. Wrapper Types
| Primitive | Size | Wrapper (needed in `List<T>`, `Map<K,V>`) | Useful static helpers |
|---|---|---|---|
| `byte` | 8-bit | `Byte` | `Byte.toUnsignedInt(b)` |
| `char` | 16-bit UTF-16 | `Character` | `Character.isLetterOrDigit(c)`, `Character.toLowerCase(c)`, `Character.isWhitespace(c)` |
| `int` | 32-bit | `Integer` | `Integer.parseInt("42")`, `Integer.MIN_VALUE`, `Integer.MAX_VALUE` |
| `long` | 64-bit | `Long` | `Long.parseLong("42")`, suffix `100_000L` |
| `double` | 64-bit | `Double` | `Double.parseDouble("3.14")` |
| `boolean` | true/false | `Boolean` | — |

> **Trap:** Always compare wrapper objects (`Integer`, `String`) with `.equals()`, **never** `==` (`==` checks reference identity!).

### `String` vs. `StringBuilder` (Crucial for DSA & I/O)
Strings are **immutable**. Concatenating in a loop (`s += c`) is O(n²); use `StringBuilder` for O(n).

```java
String s = "  Hello, Java!  ";
s.length();                  // length (method, NOT .length field like arrays)
s.charAt(0);                 // index char
s.substring(2, 7);           // [start, end) -> "Hello"
s.trim();                    // or s.strip() (Unicode-aware)
s.toLowerCase();
s.equals("other");           // NEVER use ==
s.equalsIgnoreCase("other");
s.contains("Java");
s.startsWith("--");
s.split("\\s+");             // split on whitespace (regex!)
char[] chars = s.toCharArray();
String fromChars = new String(chars);

StringBuilder sb = new StringBuilder();
sb.append("abc").append(123);
sb.deleteCharAt(sb.length() - 1);
sb.reverse();
String result = sb.toString();
```

---

## 2. Arrays & Collections (DSA Muscle Memory)

### Arrays
```java
int[] a = new int[5];                 // all 0s
int[] b = {1, 2, 3, 4};
int len = a.length;                   // field, no ()
Arrays.fill(a, -1);
Arrays.sort(b);                       // ascending (primitives)
Arrays.sort(intervals, (x, y) -> Integer.compare(x[0], y[0])); // 2D array by col 0
Arrays.copyOfRange(b, 1, 3);          // [1, 3) -> {2, 3}
String repr = Arrays.toString(b);     // "[1, 2, 3, 4]"
```

### `List<T>` (`ArrayList` / `LinkedList`)
```java
List<Integer> list = new ArrayList<>();
list.add(10);
list.get(0);
list.set(0, 99);
list.remove(list.size() - 1);         // O(1) pop from end
list.size();
list.isEmpty();
Collections.sort(list);
Collections.reverse(list);
List<String> fixed = List.of("a", "b"); // immutable!
```

### `Map<K, V>` (`HashMap`)
```java
Map<String, Integer> freq = new HashMap<>();
freq.put("apple", 1);
freq.getOrDefault("apple", 0);        // returns 0 if absent
freq.containsKey("apple");
freq.remove("apple");

// Idiomatic counting:
freq.put(word, freq.getOrDefault(word, 0) + 1);
// or:
freq.merge(word, 1, Integer::sum);

// Idiomatic grouping (e.g., Group Anagrams):
map.computeIfAbsent(key, k -> new ArrayList<>()).add(val);

// Iterating:
for (Map.Entry<String, Integer> e : freq.entrySet()) {
    String k = e.getKey();
    int v = e.getValue();
}
```

### `Set<T>` (`HashSet`)
```java
Set<Integer> seen = new HashSet<>();
boolean added = seen.add(x);          // false if x was already present! (Great for Contains Duplicate)
seen.contains(x);
seen.remove(x);
```

### Stack & Queue: Use `ArrayDeque<T>` (NOT legacy `Stack`)
```java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(1);        // addFirst
stack.peek();         // peekFirst (null if empty)
stack.pop();          // removeFirst (throws NoSuchElementException if empty)

Deque<Integer> queue = new ArrayDeque<>();
queue.offer(1);       // addLast
queue.peek();         // peekFirst
queue.poll();         // removeFirst (null if empty)
```

### Heap (`PriorityQueue<T>`)
```java
// Min-heap by default:
PriorityQueue<Integer> minHeap = new PriorityQueue<>();
// Max-heap:
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
// Custom comparator (AVOID `a - b` because of integer overflow; use Integer.compare):
PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

pq.offer(x);
pq.peek();
pq.poll();
```

---

## 3. OOP, Records, Interfaces & Exceptions

```java
// Quick immutable data holder (Java 16+):
public record Pair(String key, int count) {}

// Classic class:
public class Node {
    private final int val;
    public Node(int val) { this.val = val; }
    public int val() { return val; }
}

// Try-with-resources (auto-closes InputStream / BufferedReader / Socket):
try (BufferedReader br = new BufferedReader(new FileReader(path))) {
    String line;
    while ((line = br.readLine()) != null) {
        // process line
    }
} catch (IOException e) {
    System.err.println("I/O error: " + e.getMessage());
    System.exit(1);
}
```

---

## 4. Week 1 APIs: Byte I/O & Buffered Text I/O

```java
// Raw byte reading (MiniCat)
try (InputStream in = new FileInputStream(filePath)) { // or System.in
    byte[] buf = new byte[1024];
    int bytesRead;
    while ((bytesRead = in.read(buf)) != -1) {
        System.out.write(buf, 0, bytesRead);
    }
    System.out.flush();
}

// Line-by-line text reading (MiniWc, MiniGrep, MiniTail)
try (BufferedReader reader = new BufferedReader(
        new InputStreamReader(new FileInputStream(filePath), StandardCharsets.UTF_8))) {
    String line;
    while ((line = reader.readLine()) != null) {
        // note: readLine() strips '\n' and '\r\n'!
    }
}

// Reading from stdin when no file arg is passed:
InputStream source = (filename == null) ? System.in : new FileInputStream(filename);
```

---

## 5. Week 2 APIs: `ProcessBuilder` & `Process`

```java
ProcessBuilder pb = new ProcessBuilder("ls", "-la");
pb.directory(new File("/some/dir"));                 // working directory (for `cd` in mysh>)

// Redirect output to a file (`>`):
pb.redirectOutput(ProcessBuilder.Redirect.to(new File("out.txt")));
// Or inherit parent console:
// pb.inheritIO();

Process p = pb.start();

// Read stdout & stderr (drain concurrently if output can exceed OS pipe buffer ~64KB!)
try (var out = new BufferedReader(new InputStreamReader(p.getInputStream()));
     var err = new BufferedReader(new InputStreamReader(p.getErrorStream()))) {
    // ...
}

// Timeout handling:
boolean finished = p.waitFor(5, TimeUnit.SECONDS);
if (!finished) {
    p.destroyForcibly();
    p.waitFor();
}
int exitCode = p.exitValue();

// Native Java 9+ pipeline (`cmd1 | cmd2`):
List<Process> pipeline = ProcessBuilder.startPipeline(List.of(pb1, pb2));
```

---

## 6. Weeks 3–4 APIs: Threads, Locks, Atomics & `wait`/`notifyAll`

### Creating & Joining Threads
```java
Thread t = new Thread(() -> {
    // work here
}, "worker-1");
t.start();       // NEVER call t.run() directly (that runs on the current thread!)
t.join();        // wait for t to finish
```

### Three Ways to Fix a Race Condition
```java
// 1. synchronized monitor
private int count = 0;
public synchronized void increment() { count++; }

// 2. ReentrantLock (ALWAYS unlock in finally!)
private final ReentrantLock lock = new ReentrantLock();
public void incrementWithLock() {
    lock.lock();
    try {
        count++;
    } finally {
        lock.unlock();
    }
}

// TryLock with timeout (Day 25 deadlock avoidance):
if (lock.tryLock(100, TimeUnit.MILLISECONDS)) {
    try { /* critical section */ }
    finally { lock.unlock(); }
}

// 3. AtomicInteger (lock-free CAS)
private final AtomicInteger atomicCount = new AtomicInteger(0);
atomicCount.incrementAndGet();
```

### `ConcurrentHashMap` Merging (Day 19)
```java
ConcurrentHashMap<String, Long> totals = new ConcurrentHashMap<>();
// Thread-safe atomic increment/merge:
totals.merge(word, localCount, Long::sum);
```

### Guarded Blocks: `wait()` / `notifyAll()` (Day 22–23)
Always wait inside a **`while` loop** (never `if`!) to guard against spurious wakeups and re-check the condition after waking:
```java
public synchronized void put(T item) throws InterruptedException {
    while (size == capacity) {
        wait(); // releases intrinsic lock and suspends until notified
    }
    // insert item...
    notifyAll(); // wake waiting consumers
}
```

### Inspecting Deadlocks from Terminal (Day 24)
```bash
jps -l          # find PID of your stuck Java process
jstack <PID>    # prints thread dump + "Found one Java-level deadlock"
```

---

## 7. Quick Terminal Compile & Run (Without Build Tools)

```bash
# Single file (Java 11+ can run directly, or javac + java):
javac -d out src/MiniCat.java
java -cp out MiniCat testdata/sample.txt

# Multiple files in a package/folder:
javac -d out $(find src -name '*.java')
```
