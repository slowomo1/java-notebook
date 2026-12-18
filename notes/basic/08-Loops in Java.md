# Loops in Java

## 1. What is a Loop?

A loop is a programming structure that repeatedly executes a block of code while a specified condition allows it to continue.

Loops prevent programmers from having to write the same instructions repeatedly.

For example, instead of writing ten separate print statements, a loop can print the same message ten times.

## 2. The `for` Loop

A `for` loop is commonly used when the number of repetitions is known or controlled by a counter.

Syntax:

```java
for (initialisation; condition; update) {
    // Code to execute
}
```

Example:

```java
for (int i = 1; i <= 5; i++) {
    System.out.println(i);
}
```

Output:

```text
1
2
3
4
5
```

### Understanding the three components

- Initialisation: Creates or sets the loop variable.
- Condition: Determines whether the loop continues.
- Update: Changes the loop variable after each iteration.

## 3. The `while` Loop

A `while` loop repeats as long as its condition remains true.

It is useful when the number of repetitions is not known beforehand.

```java
int count = 1;

while (count <= 5) {
    System.out.println(count);
    count++;
}
```

The condition is checked before each iteration.

If the condition is initially false, the loop body will never execute.

## 4. The `do-while` Loop

A `do-while` loop executes its body at least once before checking its condition.

```java
int count = 1;

do {
    System.out.println(count);
    count++;
} while (count <= 5);
```

The condition is checked after each iteration.

This is useful when an operation must happen at least once, such as displaying an initial menu.

Notice the semicolon after the `while` condition.

## 5. Comparing the Three Loops

| Loop | Condition checked | Minimum executions |
|---|---|---|
| `for` | Before each iteration | 0 |
| `while` | Before each iteration | 0 |
| `do-while` | After each iteration | 1 |

## 6. The `break` Statement

`break` immediately terminates the nearest enclosing loop.

```java
for (int i = 1; i <= 10; i++) {

    if (i == 5) {
        break;
    }

    System.out.println(i);
}
```

Output:

```text
1
2
3
4
```

## 7. The `continue` Statement

`continue` skips the remaining instructions in the current iteration and moves to the next iteration.

```java
for (int i = 1; i <= 5; i++) {

    if (i == 3) {
        continue;
    }

    System.out.println(i);
}
```

Output:

```text
1
2
4
5
```

## 8. Nested Loops

A nested loop is a loop inside another loop.

```java
for (int i = 1; i <= 3; i++) {

    for (int j = 1; j <= 2; j++) {
        System.out.println(i + " " + j);
    }
}
```

The inner loop completes its iterations for each iteration of the outer loop.

Nested loops are commonly used with two-dimensional arrays and tables.

## 9. Infinite Loops

An infinite loop continues indefinitely unless something inside the loop terminates it or the program is interrupted.

Example:

```java
while (true) {
    System.out.println("Running...");
}
```

Infinite loops can be intentional, especially in servers that continuously wait for incoming requests.

However, accidental infinite loops can cause programs to become unresponsive.

## 10. Common Mistakes

- Forgetting to update the loop variable.
- Using the wrong comparison operator.
- Creating an infinite loop unintentionally.
- Off-by-one errors, such as using `<` instead of `<=`.
- Forgetting that `continue` skips the rest of the current iteration.
- Forgetting the semicolon in a `do-while` loop.

## Key Takeaway

Loops automate repetition. Choose the loop based on whether you know the number of repetitions and whether the instructions must execute at least once.