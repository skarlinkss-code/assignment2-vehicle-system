# Assignment 2 - Vehicle Management System

## 1. Project Overview

The Vehicle Management System is a Java console application that demonstrates the main principles of Object-Oriented Programming (OOP).

The program creates three types of vehicles, assigns drivers to them, and displays their information using an array and a loop.

The main concepts used in this project are:

- Inheritance
- Abstraction
- Encapsulation
- Polymorphism
- Method Overriding
- Composition
- Aggregation

## 2. Class Hierarchy

### Vehicle (Abstract Superclass)

Vehicle is an abstract class that contains common properties and methods for all vehicles.

Fields:
- brand (String)
- year (int)
- driver (Driver)

Abstract methods:
- startEngine()
- stopEngine()

Concrete methods:
- displayInfo()
- setDriver()
- createDriver()

The constructor initializes the brand and year of a vehicle.

### Car

Car extends Vehicle and represents a passenger car.

Additional fields:
- doors (int)
- fuelType (String)

### Motorcycle

Motorcycle extends Vehicle and represents a motorcycle.

Additional field:
- hasSidecar (boolean)

### Truck

Truck extends Vehicle and represents a truck.

Additional fields:
- capacity (double)
- numAxles (int)

### Driver

The Driver class stores information about a driver.

Fields:
- name (String)
- licenseNumber (String)

Method:
- displayDriverInfo()

### Main

The Main class is the entry point of the program. It creates vehicles and drivers, assigns drivers to vehicles, and processes an array using a for loop.

## 3. OOP Principles

### Inheritance

Car, Motorcycle and Truck directly inherit from the Vehicle class using the extends keyword.

Inheritance reduces code duplication because all subclasses share common fields and methods.

The super keyword is used to call the constructor of the parent class.

### Abstraction

Vehicle is an abstract class that cannot be instantiated directly.

It contains abstract methods that must be implemented by its concrete subclasses.

### Encapsulation

Private and protected access modifiers are used to control access to class fields.

- Private fields are accessible only inside their own class.
- Protected fields are accessible within the same package and by subclasses.
- Default access allows access within the same package.
- Public methods can be accessed from other classes.

### Method Overriding

Each subclass overrides the following methods:

- startEngine()
- stopEngine()
- displayInfo()

Each vehicle has its own engine messages and additional information.

The super.displayInfo() method is used to display common vehicle information.

### Polymorphism

An array of type Vehicle stores objects of different subclasses.

```java
Vehicle[] vehicles = {car, motorcycle, truck};
```

Java automatically selects the correct overridden method depending on the actual object type.

### Aggregation

A Driver object can exist independently and can be assigned to multiple vehicles.

```java
Driver driver1 = new Driver("Abay", "KZ12345");

car.setDriver(driver1);
truck.setDriver(driver1);
```

In this example, the same driver is assigned to both the car and the truck.

### Composition

The createDriver() method creates a new Driver object inside a vehicle.

```java
motorcycle.createDriver("Ali", "KZ67890");
```

This demonstrates internal object creation. The current design also allows driver reassignment, so exclusive ownership is not enforced.

### Null Handling

The program checks whether a driver is assigned before displaying driver information.

This prevents a NullPointerException when a vehicle has no driver.

## 4. How to Compile and Run

### Requirements

- Java JDK 21
- IntelliJ IDEA or a terminal

### Using IntelliJ IDEA

1. Open the project.
2. Open the src folder.
3. Open Main.java.
4. Click the Run button.

### Using Terminal

Open the terminal in the project directory and execute:

```bash
cd src
javac *.java
java Main
```

## 5. Program Output

The program creates three vehicles:

| Vehicle | Brand | Year | Driver |
|---------|-------|------|--------|
| Car | BMW | 2022 | Abay |
| Motorcycle | Yamaha | 2023 | Ali |
| Truck | Volvo | 2020 | Abay |

Each vehicle starts its engine, displays its information and stops its engine.

### Screenshot

![Program Output](docs/screenshots/output.png)

## 6. Testing

The following functionality was verified during the program execution:

- Creation of all three vehicle types.
- Constructor chaining using super.
- Correct execution of overridden methods.
- Assignment of drivers to vehicles.
- Sharing one driver between multiple vehicles.
- Storage of different vehicle types in one array.
- Processing vehicles using a for loop.

The program finished successfully with exit code 0.

## 7. Git Workflow

The following branches were used during development:

| Branch | Purpose |
|--------|---------|
| main | Working version of the project |
| feature/vehicle | Vehicle superclass and subclasses |
| feature/driver | Driver class and vehicle relationships |
| feature/main | Main program and array processing |
| feature/docs | Documentation and screenshots |

## 8. Reflection

During this assignment, I learned how inheritance can simplify the structure of a Java program. Instead of writing the same fields and methods in every class, I created one abstract Vehicle class and reused its functionality in the subclasses. Method overriding helped me customize the behavior of each vehicle while keeping the same method names.

One challenge was understanding the difference between protected and default access modifiers because both allow access within the same package. I learned that protected members can also be inherited by subclasses in other packages. I also faced an error when my Car class did not extend Vehicle correctly. Fixing this problem helped me understand inheritance, constructors and polymorphism better.
## 9. UML Class Diagram

```mermaid
classDiagram
    Vehicle <|-- Car
    Vehicle <|-- Motorcycle
    Vehicle <|-- Truck
    Vehicle "0..*" o-- "0..1" Driver

    class Vehicle {
        <<abstract>>
        #String brand
        #int year
        -Driver driver
        +Vehicle(String brand, int year)
        +startEngine()*
        +stopEngine()*
        +displayInfo()
        +setDriver(Driver driver)
        +createDriver(String name, String licenseNumber)
    }

    class Car {
        -int doors
        -String fuelType
        +startEngine()
        +stopEngine()
        +displayInfo()
    }

    class Motorcycle {
        -boolean hasSidecar
        +startEngine()
        +stopEngine()
        +displayInfo()
    }

    class Truck {
        -double capacity
        -int numAxles
        +startEngine()
        +stopEngine()
        +displayInfo()
    }

    class Driver {
        -String name
        -String licenseNumber
        +displayDriverInfo()
    }
```