# Data Types and Variables in Java

## 1. What is a Variable?

A variable is a named storage location used to hold a value that a program can access and manipulate.

Example:

```java
int age = 20;
```

- `int`: Data type.
- `age`: Variable name.
- `20`: Assigned value.
- `=`: Assignment operator.

## 2. What is a Data Type?

A data type determines what kind of value a variable can hold and what operations can be performed on it.

Java is a statically typed language. This means variable types are declared and checked by the compiler.

## 3. Primitive Data Types

Java has eight primitive data types.

| Type | Description | Example |
|---|---|---|
| `byte` | 8-bit signed integer | `byte age = 20;` |
| `short` | 16-bit signed integer | `short number = 300;` |
| `int` | 32-bit signed integer | `int score = 100;` |
| `long` | 64-bit signed integer | `long population = 8000000L;` |
| `float` | 32-bit floating-point | `float price = 10.5f;` |
| `double` | 64-bit floating-point | `double weight = 65.5;` |
| `char` | Single UTF-16 code unit | `char grade = 'A';` |
| `boolean` | True or false | `boolean active = true;` |

## 4. Reference Types

Reference types hold references to objects rather than storing primitive values directly.

Examples include:
- String
- Arrays
- Classes
- Interfaces
- Enums

Example:

```java
String name = "John";
int[] numbers = {1, 2, 3};
```

## 5. Declaring and Initialising Variables

Declaration:

```java
int age;
```

Initialisation:

```java
age = 20;
```

Declaration and initialisation together:

```java
int age = 20;
```

## 6. Variable Naming Rules

- Names can contain letters, digits, underscores and dollar signs.
- Names cannot begin with a digit.
- Java keywords cannot be used as variable names.
- Java is case-sensitive.
- Use descriptive names.

Convention: Java variables and methods use `camelCase`.

```java
int studentAge;
String firstName;
```

## 7. Constants

A constant is a value that cannot be reassigned after initialisation.

Java uses `final` to prevent reassignment.

```java
final double PI = 3.14159;
```

By convention, constants use uppercase letters with underscores separating words.

## 8. Type Conversion

### Widening Conversion

Converting a smaller compatible primitive type into a larger type.

```java
int number = 10;
double result = number;
```

This conversion is generally performed automatically.

### Narrowing Conversion

Converting a larger primitive type into a smaller type.

```java
double price = 19.99;
int rounded = (int) price;
```

Output:

```text
19
```

Narrowing can lose information.

## 9. Type Casting

Type casting explicitly converts a value from one type to another.

```java
double value = 9.8;
int result = (int) value;
```

The fractional part is discarded.

## 10. The String Type

`String` is a reference type used to represent text.

```java
String message = "Hello Java";
```

Strings are immutable: operations that appear to modify a String produce a new String rather than changing the existing object.

## 11. Common Mistakes

- Assigning incompatible types without conversion.
- Forgetting `L` for large long literals when necessary.
- Forgetting `f` on float literals.
- Using `==` to compare String contents instead of `.equals()`.
- Assuming narrowing conversions always preserve information.

## Key Takeaway

Variables store values or object references. Data types determine what kind of data can be stored and how Java handles it.