# Week 4: Producer-Consumer, Deadlocks & Log Aggregator

Build a bounded blocking queue with `wait()`/`notifyAll()`, inspect a deliberate deadlock with `jstack`, fix it with lock ordering & `tryLock()`, and build a thread-safe log aggregator with graceful shutdown.

## Run From Terminal

```bash
javac -d out src/*.java
java -cp out DeadlockLab
# In another terminal:
jps -l
jstack <PID>
```
