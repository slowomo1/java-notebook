# Methods and Parameters in Java

## 1. What is a Method?

A method is a named block of code defined inside a class that performs a particular operation.

Methods help divide programs into smaller, reusable units of functionality.

Instead of repeatedly writing the same instructions, you can define a method once and call it whenever needed.

## 2. Declaring a Method

Example:

```java
public static void greet() {
    System.out.println("Hello!");
}
```

### Understanding the declaration

| Component | Meaning |
|---|---|
| `public` | Access modifier |
| `static` | Method belongs to the class |
| `void` | Method does not return a value |
| `greet` | Method name |
| `()` | Parameter list |
| `{}` | Method body |

## 3. Calling a Method

Declaring a method does not automatically execute it.

It must be called.

```java
public class Main {

    public static void greet() {
        System.out.println("Hello!");
    }

    public static void main(String[] args) {
        greet();
    }
}
```

Output:

```text
Hello!
```

## 4. Parameters and Arguments

A parameter is a variable declared in a method's definition.

An argument is the actual value supplied when the method is called.

Example:

```java
public static void greet(String name) {
    System.out.println("Hello " + name);
}
```

Calling the method:

```java
greet("John");
```

- `String name` is the parameter.
- `"John"` is the argument.

## 5. Methods with Multiple Parameters

A method can accept multiple parameters.

```java
public static int add(int a, int b) {
    return a + b;
}
```

Calling it:

```java
int result = add(5, 10);
```

The method receives two arguments and returns their sum.

## 6. Return Types

A return type specifies the kind of value a method produces.

Examples:

```java
public static int getAge() {
    return 20;
}
```

```java
public static String getName() {
    return "John";
}
```

```java
public static boolean isAdult(int age) {
    return age >= 18;
}
```

### The `void` Return Type

`void` indicates that a method does not return a value.

```java
public static void displayMessage() {
    System.out.println("Welcome");
}
```

## 7. The `return` Keyword

The `return` keyword ends a method and optionally sends a value back to the caller.

```java
public static int square(int number) {
    return number * number;
}
```

A method with a non-void return type must return an appropriate value on every possible path.

## 8. Method Overloading

Method overloading allows multiple methods in the same class to share a name, provided they have different parameter lists.

Example:

```java
public static int add(int a, int b) {
    return a + b;
}

public static double add(double a, double b) {
    return a + b;
}

public static int add(int a, int b, int c) {
    return a + b + c;
}
```

Java selects the appropriate method based on the arguments supplied.

Changing only the return type is not sufficient to overload a method.

## 9. Static vs Instance Methods

### Static methods

Belong to the class and can be called using the class name.

```java
Math.max(10, 20);
```

### Instance methods

Belong to objects and are called through an object reference.

```java
Car car = new Car();
car.accelerate();
```

## 10. Java Passes Arguments by Value

Java always passes arguments by value.

For primitive types, the method receives a copy of the primitive value.

For objects, the method receives a copy of the object reference. It can use that reference to modify the referenced object's state, but reassigning the parameter does not change the caller's reference.

## 11. Variable Scope

Scope determines where a variable can be accessed.

Examples:
- Local variables exist within the method or block where they are declared.
- Instance fields belong to individual objects.
- Static fields belong to the class.

## 12. Common Mistakes

- Declaring a method but forgetting to call it.
- Forgetting to return a value from a non-void method.
- Confusing parameters with arguments.
- Trying to access instance members directly from a static context.
- Expecting Java to pass objects by reference.
- Assuming overloaded methods can differ only by return type.

## Key Takeaway

Methods divide programs into reusable operations. Parameters allow methods to receive input, while return values allow them to produce results.