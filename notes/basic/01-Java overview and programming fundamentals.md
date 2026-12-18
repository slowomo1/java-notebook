# Introduction to Object-Oriented Programming (OOP)

## 1. What is OOP?

Object-Oriented Programming (OOP) is a programming paradigm that organises software around **objects**, which represent entities with data (state) and behaviour (methods).

Instead of organising a program entirely around individual instructions and functions, OOP groups related data and operations together.

For example, a car has:
- State: colour, brand, speed, fuel level.
- Behaviour: accelerate, brake, start, stop.

In OOP, we can represent a car as an object containing these properties and behaviours.

## 2. Important OOP Terminology

| Term | Meaning |
|---|---|
| Class | A blueprint used to create objects. |
| Object | An instance of a class. |
| Attribute / Field | Data belonging to an object. |
| Method | A function defined inside a class. |
| State | The current values of an object's fields. |
| Behaviour | What an object can do through its methods. |

## 3. The Four Pillars of OOP

### Encapsulation
Combining data and the methods that operate on that data within a class, while controlling access to the internal state.

Example: A bank account controls how its balance can be modified rather than allowing arbitrary changes.

### Abstraction
Hiding unnecessary implementation details and exposing only the functionality users need.

Example: You use a car's accelerator without needing to understand how its engine works internally.

### Inheritance
Allowing one class to acquire accessible fields and methods from another class.

Example: A `Dog` class can inherit common properties and behaviour from an `Animal` class.

### Polymorphism
Allowing different objects to respond to the same method call in different ways.

Example: Different animal classes can implement their own versions of `makeSound()`.

## 4. Why Use OOP?

- Organises complex programs into manageable components.
- Encourages code reuse.
- Makes software easier to maintain and extend.
- Helps represent real-world entities and relationships.
- Separates responsibilities between classes.

## 5. Java and OOP

Java is primarily an object-oriented programming language. It supports classes, objects, inheritance, encapsulation, abstraction and polymorphism.

However, Java also supports primitive types and static methods, so not everything in a Java program must be an object.

## 6. Important Distinction

OOP is a programming paradigm, not a programming language.

Java, C++, C# and Python support object-oriented programming, although they implement it differently.

## Key Takeaway

OOP is about organising a program into objects that combine data and behaviour, making larger software systems easier to organise and maintain.