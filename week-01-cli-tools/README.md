# Week 1: Mini CLI Utilities (Raw Java)

Build `cat`, `wc`, `grep`, and `tail -n` clones using raw Java I/O (`FileInputStream`, `BufferedReader`, `byte[]`, `ArrayDeque`).

## Run From Terminal

```bash
javac -d out src/*.java
java -cp out MiniCat testdata/sample.txt
```

Compare your output against Unix tools:
```bash
wc testdata/sample.txt
grep -n "Java" testdata/sample.txt
tail -n 3 testdata/sample.txt
```
