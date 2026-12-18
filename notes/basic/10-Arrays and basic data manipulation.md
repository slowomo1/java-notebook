# Arrays and Basic Data Manipulation in Java

## 1. What is an Array?

An array is a data structure that stores a fixed number of elements of the same type.

Arrays allow multiple related values to be stored under one variable name.

Example:

```java
int[] scores = {70, 85, 90, 65};
```

Instead of creating four separate integer variables, the values are stored in one array.

## 2. Declaring and Creating Arrays

Declaration:

```java
int[] numbers;
```

Creation:

```java
numbers = new int[5];
```

Declaration and creation together:

```java
int[] numbers = new int[5];
```

This creates an array capable of storing five integers.

The elements receive default values. For an `int` array, each element initially contains `0`.

## 3. Initialising an Array

You can initialise an array with values directly.

```java
int[] numbers = {10, 20, 30, 40};
```

Java determines the array length from the number of supplied elements.

## 4. Accessing Array Elements

Array elements are accessed using their index.

Java arrays use zero-based indexing.

```java
int[] numbers = {10, 20, 30, 40};

System.out.println(numbers[0]); // 10
System.out.println(numbers[1]); // 20
System.out.println(numbers[2]); // 30
```

The first element is at index `0`, not index `1`.

## 5. Modifying Array Elements

You can change an element by assigning a new value to its index.

```java
int[] numbers = {10, 20, 30};

numbers[1] = 50;
```

The array now contains:

```text
[10, 50, 30]
```

## 6. Array Length

The `length` property gives the number of elements in an array.

```java
int[] numbers = {10, 20, 30, 40};

System.out.println(numbers.length);
```

Output:

```text
4
```

Note: Arrays use `.length`, while Strings use `.length()`.

## 7. Iterating Through Arrays

A `for` loop can access every element using its index.

```java
int[] numbers = {10, 20, 30, 40};

for (int i = 0; i < numbers.length; i++) {
    System.out.println(numbers[i]);
}
```

## 8. Enhanced For Loop

The enhanced `for` loop, also called the for-each loop, provides a simpler way to access every element.

```java
int[] numbers = {10, 20, 30, 40};

for (int number : numbers) {
    System.out.println(number);
}
```

This is useful when you need to read every element without managing its index.

## 9. Basic Array Manipulation

### Finding the Sum

```java
int[] numbers = {10, 20, 30};
int sum = 0;

for (int number : numbers) {
    sum += number;
}

System.out.println(sum);
```

### Finding the Average

```java
int[] numbers = {10, 20, 30};
int sum = 0;

for (int number : numbers) {
    sum += number;
}

double average = (double) sum / numbers.length;
```

Casting to `double` prevents integer division.

### Finding the Largest Element

```java
int[] numbers = {10, 50, 20, 40};

int largest = numbers[0];

for (int number : numbers) {
    if (number > largest) {
        largest = number;
    }
}

System.out.println(largest);
```

### Searching for a Value

```java
int[] numbers = {10, 20, 30, 40};
int target = 30;

boolean found = false;

for (int number : numbers) {
    if (number == target) {
        found = true;
        break;
    }
}
```

## 10. Multidimensional Arrays

A multidimensional array is an array containing other arrays.

A two-dimensional array is commonly used to represent rows and columns.

```java
int[][] matrix = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
};
```

Accessing an element:

```java
System.out.println(matrix[1][2]);
```

Output:

```text
6
```

The first index selects the row, and the second selects the column.

## 11. Common Array Errors

### ArrayIndexOutOfBoundsException

Occurs when accessing an index outside the valid range.

For an array of length 4, valid indexes are 0 to 3.

### Assuming arrays grow automatically

Java arrays have a fixed length after creation.

If you need a resizable collection, consider `ArrayList`.

### Confusing length with the last index

The last valid index is:

```java
array.length - 1
```

## 12. Arrays vs ArrayList

| Array | ArrayList |
|---|---|
| Fixed length | Resizable |
| Can store primitives directly | Stores objects; primitives use wrapper types |
| Uses `length` | Uses `size()` |
| Built into Java | Part of the Collections Framework |

Example:

```java
import java.util.ArrayList;

ArrayList<Integer> numbers = new ArrayList<>();

numbers.add(10);
numbers.add(20);
numbers.remove(0);
```

## Key Takeaway

Arrays store multiple values of the same type in a fixed-size structure. They can be traversed, searched, updated and used for basic data processing.