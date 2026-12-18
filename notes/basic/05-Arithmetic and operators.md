# Arithmetic and Operators in Java

## 1. What is an Operator?

An operator is a symbol that performs an operation on one or more operands.

An operand is the value or variable an operator acts upon.

Example:

```java
int result = 5 + 3;
```

`+` is the operator, while `5` and `3` are operands.

## 2. Arithmetic Operators

| Operator | Operation | Example |
|---|---|---|
| `+` | Addition | `5 + 3` |
| `-` | Subtraction | `5 - 3` |
| `*` | Multiplication | `5 * 3` |
| `/` | Division | `10 / 2` |
| `%` | Modulus (remainder) | `10 % 3` |

Example:

```java
int a = 10;
int b = 3;

System.out.println(a + b); // 13
System.out.println(a - b); // 7
System.out.println(a * b); // 30
System.out.println(a / b); // 3
System.out.println(a % b); // 1
```

## 3. Integer Division

When two integers are divided, Java performs integer division.

The fractional part is discarded.

```java
int result = 7 / 2;
System.out.println(result);
```

Output:

```text
3
```

To get a decimal result:

```java
double result = 7.0 / 2;
```

Output:

```text
3.5
```

## 4. Assignment Operators

Assignment operators assign or update variable values.

| Operator | Meaning |
|---|---|
| `=` | Assign |
| `+=` | Add and assign |
| `-=` | Subtract and assign |
| `*=` | Multiply and assign |
| `/=` | Divide and assign |
| `%=` | Modulus and assign |

Example:

```java
int score = 10;

score += 5; // score = score + 5
score -= 2; // score = score - 2
```

## 5. Increment and Decrement

| Operator | Meaning |
|---|---|
| `++` | Increase by one |
| `--` | Decrease by one |

### Prefix

Changes the value before the expression uses it.

```java
int x = 5;
int y = ++x;
```

Both `x` and `y` become 6.

### Postfix

Uses the current value before changing it.

```java
int x = 5;
int y = x++;
```

`y` becomes 5, while `x` becomes 6.

## 6. Comparison Operators

Comparison operators compare two values and return a boolean.

| Operator | Meaning |
|---|---|
| `==` | Equal to |
| `!=` | Not equal to |
| `>` | Greater than |
| `<` | Less than |
| `>=` | Greater than or equal to |
| `<=` | Less than or equal to |

Example:

```java
int age = 20;

System.out.println(age >= 18); // true
```

## 7. Operator Precedence

Operator precedence determines which operations are evaluated first.

Example:

```java
int result = 5 + 3 * 2;
```

Multiplication occurs first, giving 11.

Parentheses can make evaluation order explicit:

```java
int result = (5 + 3) * 2;
```

Result: 16.

## 8. Common Mistakes

- Expecting integer division to produce decimals.
- Confusing `=` with `==`.
- Misunderstanding prefix and postfix operators.
- Forgetting operator precedence.
- Dividing an integer by zero, which causes an `ArithmeticException`.

## Key Takeaway

Operators allow programs to calculate values, compare data and update variables.