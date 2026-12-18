# Boolean Logic in Java

## 1. What is Boolean Logic?

Boolean logic is a system of reasoning that works with two possible values:

- `true`
- `false`

In programming, boolean logic allows a program to make decisions based on conditions.

Java uses the primitive `boolean` data type to represent these values.

```java
boolean isLoggedIn = true;
boolean hasPermission = false;
```

## 2. Logical Operators

Java provides three main logical operators.

| Operator | Name | Meaning |
|---|---|---|
| `&&` | AND | True only when both conditions are true. |
| `||` | OR | True when at least one condition is true. |
| `!` | NOT | Reverses a boolean value. |

## 3. AND Operator (`&&`)

Both conditions must be true for the entire expression to be true.

Example:

```java
int age = 20;
boolean hasID = true;

boolean canEnter = age >= 18 && hasID;
```

`canEnter` is true because both conditions are satisfied.

Truth table:

| A | B | A && B |
|---|---|---|
| true | true | true |
| true | false | false |
| false | true | false |
| false | false | false |

## 4. OR Operator (`||`)

At least one condition must be true.

```java
boolean hasCash = false;
boolean hasCard = true;

boolean canPay = hasCash || hasCard;
```

`canPay` is true because the user has a card.

Truth table:

| A | B | A \|\| B |
|---|---|---|
| true | true | true |
| true | false | true |
| false | true | true |
| false | false | false |

## 5. NOT Operator (`!`)

Reverses a boolean value.

```java
boolean isRaining = false;

System.out.println(!isRaining);
```

Output:

```text
true
```

## 6. Combining Conditions

Logical operators allow multiple conditions to be combined.

```java
int age = 22;
boolean isStudent = true;

if (age >= 18 && isStudent) {
    System.out.println("Eligible for student services");
}
```

## 7. Short-Circuit Evaluation

Java's `&&` and `||` operators use short-circuit evaluation.

This means Java may skip evaluating the second condition if the result is already determined by the first.

For AND:

```java
false && someCondition
```

The result must be false, so Java does not need to evaluate the second condition.

For OR:

```java
true || someCondition
```

The result must be true, so Java skips the second condition.

This can prevent unnecessary operations and is important when conditions have side effects or depend on valid objects.

## 8. Common Mistakes

- Using `&` instead of `&&` when short-circuit behaviour is required.
- Using `|` instead of `||` when short-circuit behaviour is required.
- Confusing assignment (`=`) with comparison (`==`).
- Forgetting that logical expressions produce boolean results.
- Writing unnecessary comparisons such as `isActive == true` instead of simply `isActive`.

## Key Takeaway

Boolean logic allows programs to evaluate conditions and determine whether something is true or false. Logical operators combine or reverse these conditions.