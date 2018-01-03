# Chain of Responsibility in Java

**Pattern type:** Behavioral (GoF).

Each support handler either resolves a ticket or delegates to the next handler.

## Design tradeoff

Reorder handlers without changing the caller. An overly broad early handler can hide later ones.

## Big O complexity

For h handlers with constant-cost criteria, worst-case time and recursive stack space are O(h).

## Run the example and tests

```sh
javac ChainofResponsibilityExample.java PatternTest.java
java ChainofResponsibilityExample
java -ea PatternTest
```

Example output

```text
Billing
```
