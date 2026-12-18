# Classes and Objects in Java

## 1. What is a Class?

A class is a blueprint or template that defines the fields and methods its objects can have.

A class describes what an object should contain and what it should be able to do.

## 2. What is an Object?

An object is an instance of a class.

When an object is created, memory is allocated for its instance state.

For example, `Car` can be a class, while `toyota` and `honda` are individual objects created from that class.

## 3. Defining a Class

```java
public class Car {

    String brand;
    String colour;
    int speed;

    void accelerate() {
        speed += 10;
    }

    void brake() {
        speed -= 10;
    }
}
```

### Understanding the code

- `class Car`: Declares a class named Car.
- `brand`, `colour`, `speed`: Fields that store an object's data.
- `accelerate()`: A method that increases the speed.
- `brake()`: A method that decreases the speed.

## 4. Creating Objects

Objects are commonly created using the `new` keyword.

```java
public class Main {

    public static void main(String[] args) {

        Car toyota = new Car();

        toyota.brand = "Toyota";
        toyota.colour = "Black";
        toyota.speed = 0;

        toyota.accelerate();

        System.out.println(toyota.speed);
    }
}
```

Output:

```text
10
```

### Understanding Object Creation

```java
Car toyota = new Car();
```

- `Car`: The reference variable's declared type.
- `toyota`: The reference variable.
- `new`: Requests creation of a new object.
- `Car()`: Calls the class constructor.

The variable `toyota` holds a reference to the created object.

## 5. Constructors

A constructor is a special class member used when creating an object. It commonly initialises an object's fields.

A constructor:
- Has the same name as the class.
- Has no return type, not even `void`.
- Runs when an object is created using it.

Example:

```java
public class Car {

    String brand;
    int speed;

    public Car(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
}
```

Creating an object:

```java
Car car = new Car("Toyota", 50);
```

## 6. The `this` Keyword

`this` refers to the current object.

It is often used to distinguish instance fields from constructor or method parameters with the same names.

```java
this.brand = brand;
```

The left side refers to the object's field, while the right side refers to the parameter.

## 7. Instance Members vs Static Members

### Instance members
Belong to individual objects.

Each object has its own instance fields.

### Static members
Belong to the class itself rather than individual instances.

```java
public class Car {

    static int numberOfCars = 0;

    public Car() {
        numberOfCars++;
    }
}
```

Access a static field using the class name:

```java
System.out.println(Car.numberOfCars);
```

## 8. Object References

Multiple reference variables can refer to the same object.

```java
Car first = new Car("Toyota", 50);
Car second = first;

second.speed = 100;

System.out.println(first.speed);
```

Output:

```text
100
```

Both references point to the same object.

## 9. Common Mistakes

- Confusing a class with an object.
- Forgetting to use `new` when creating an ordinary class instance.
- Giving a constructor a return type.
- Assuming every field must be static.
- Thinking that assigning an object reference creates a new independent object.

## Key Takeaway

A class defines the structure and behaviour of objects. Objects are individual instances created from that class, with their own state.