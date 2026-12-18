# Week 1: Mini CLI Utilities (Raw Java)

From-scratch Java implementations of Unix CLI utilities (`cat`, `wc`, `grep`, `head`, `tail`) using only standard library I/O (`FileInputStream`, `InputStreamReader`, `BufferedReader`, `byte[]` buffers, and `ArrayDeque`).

## Build

```bash
javac -d out src/*.java
```

## Usage

| Tool | Command | Notes |
|---|---|---|
| `MiniCat` | `java -cp out MiniCat testdata/sample.txt` | Streams files in raw `byte[]` chunks with line numbering |
| `MiniWc` | `java -cp out MiniWc [-l] [-w] [-c] [file]` | Single-pass line/word/byte count; reads `System.in` when no file is given |
| `MiniGrep` | `java -cp out MiniGrep [-i] [-v] <pattern> <file>...` | Case-insensitive (`-i`), invert match (`-v`), multi-file search, Unix exit codes |
| `MiniHead` | `java -cp out MiniHead [-n N] [file]` | Prints first `N` lines (default `10`), stops reading early; supports `System.in` |
| `MiniTail` | `java -cp out MiniTail [-n N] [file]` | Prints last `N` lines (default `10`) in $O(N)$ memory; supports `System.in` |

## Buffered I/O Notes

- **Raw byte buffering (`MiniCat`, `MiniWc`):** Instead of calling `InputStream.read()` one byte (one syscall) at a time, reading into a fixed `byte[1024]` array amortizes OS read overhead while tracking state (newlines, word boundaries) across chunk boundaries.
- **Character decoding & line buffering (`MiniGrep`, `MiniHead`, `MiniTail`):** Wrapping an `InputStream` in `InputStreamReader` + `BufferedReader` lets files and piped `System.in` share one `readLine()` path.
- **Bounded memory (`MiniTail`):** Keeping a sliding window in `ArrayDeque` (`offerLast` + `pollFirst` whenever `size() > N`) guarantees $O(N)$ RAM even on 100 MB+ files or unbounded `System.in` streams.

## Verify Against Unix Tools

```bash
wc testdata/sample.txt && java -cp out MiniWc testdata/sample.txt
grep -n -i "java" testdata/sample.txt && java -cp out MiniGrep -i java testdata/sample.txt
head -n 3 testdata/sample.txt && java -cp out MiniHead -n 3 testdata/sample.txt
tail -n 3 testdata/sample.txt && java -cp out MiniTail -n 3 testdata/sample.txt
```
