

## 1. What are Conditional Statements?

Conditional statements allow a program to execute different blocks of code depending on whether certain conditions are true or false.

They control the decision-making flow of a program.

## 2. The `if` Statement

The `if` statement executes a block of code only when its condition evaluates to true.

```java
int age = 20;

if (age >= 18) {
    System.out.println("You are an adult");
}
```

If the condition is false, the block is skipped.

## 3. The `if-else` Statement

The `else` block executes when the `if` condition is false.

```java
int age = 16;

if (age >= 18) {
    System.out.println("Adult");
} else {
    System.out.println("Minor");
}
```

## 4. The `else-if` Statement

Used when a program needs to evaluate multiple possible conditions.

```java
int score = 75;

if (score >= 80) {
    System.out.println("Excellent");
} else if (score >= 60) {
    System.out.println("Good");
} else if (score >= 40) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}
```

Java checks the conditions from top to bottom. Once a condition is true, its block executes and the remaining branches are skipped.

## 5. Nested Conditions

A conditional statement can exist inside another conditional statement.

```java
int age = 20;
boolean hasID = true;

if (age >= 18) {
    if (hasID) {
        System.out.println("Entry allowed");
    }
}
```

Nested conditions are useful when one decision depends on another.

## 6. The `switch` Statement

A `switch` statement selects a block of code based on the value of an expression.

It is useful when comparing one value against several possible cases.

```java
int day = 2;

switch (day) {
    case 1:
        System.out.println("Monday");
        break;

    case 2:
        System.out.println("Tuesday");
        break;

    case 3:
        System.out.println("Wednesday");
        break;

    default:
        System.out.println("Unknown day");
}
```

### Understanding `switch`

- `case`: Defines a possible matching value.
- `break`: Exits the traditional switch after a matching case executes.
- `default`: Executes when no case matches.

Without `break`, traditional switch cases can fall through into subsequent cases.

## 7. Modern Switch Expressions

Modern Java also supports switch expressions using arrow labels.

```java
int day = 2;

String result = switch (day) {
    case 1 -> "Monday";
    case 2 -> "Tuesday";
    case 3 -> "Wednesday";
    default -> "Unknown day";
};
```

Unlike traditional switch statements, arrow-style cases do not fall through.

## 8. Ternary Operator

The ternary operator is a compact way to choose between two values based on a condition.

Syntax:

```java
condition ? valueIfTrue : valueIfFalse;
```

Example:

```java
int age = 20;

String status = age >= 18 ? "Adult" : "Minor";
```

## 9. When Should You Use Each?

| Statement | Best use |
|---|---|
| `if` | A single condition |
| `if-else` | Two possible outcomes |
| `else-if` | Multiple conditions or ranges |
| `switch` | Several alternatives based on one expression |
| Ternary | A short conditional value assignment |

## 10. Common Mistakes

- Forgetting braces around blocks, especially when multiple statements are involved.
- Forgetting `break` in traditional switch statements.
- Placing conditions in the wrong order.
- Using `=` instead of `==` in comparisons.
- Writing deeply nested conditions when simpler logical expressions would work.

## Key Takeaway

Conditional statements allow programs to make decisions and execute different instructions depending on the current situation.