# Week 3: Multithreading, Race Conditions & Parallel Word Counter

Reproduce race conditions, fix them 3 ways (`synchronized`, `ReentrantLock`, `AtomicInteger`), and benchmark a multi-threaded `ConcurrentHashMap` word counter on 100MB+ text (`../data/large/`).

## Run From Terminal

```bash
javac -d out src/*.java
java -cp out RaceConditionLab
```
