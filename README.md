# Assignment 1 — Divide & Conquer (Java 17, Maven)
Implements: MergeSort, QuickSort (randomized, smaller-first recursion), Deterministic Select (MoM5), Closest Pair (2D).
Collects metrics (time, depth, comparisons, allocations), writes CSV via CLI. Includes tests, optional JMH, and CI.

## Build & test
```
mvn -q -DskipTests=false test
mvn -q -DskipTests package
```
## CLI
```
java -jar target/assignment1-1.0-SNAPSHOT.jar --algo mergesort --n 20000 --out results/ms.csv
```
Options: `--algo mergesort|quicksort|select|closest`, `--n`, `--k`, `--trials`, `--out`.
# 1DAA
