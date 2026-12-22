# Assignment 2 - Vehicle Management System

Student: Bakytzhan Sayat  
Group: BDA2606

## Project Overview

In this project, I created a simple vehicle management system
using Java. The program shows information about vehicles
and their drivers.

## Classes

- Vehicle - abstract parent class with brand and year.
- Car - has doors and fuelType.
- Motorcycle - has hasSidecar.
- Truck - has capacity and numAxles.
- Driver - stores the driver's name and license number.
- Main - creates objects and runs the program.

## OOP Concepts

- Inheritance - Car, Motorcycle and Truck extend Vehicle.
- Abstraction - Vehicle has abstract methods.
- Overriding - each vehicle has its own startEngine()
  and stopEngine() methods.
- Aggregation - one driver can have several vehicles.
- Polymorphism - I use a Vehicle array and a loop.

I used private fields to protect data and protected fields
to access them in subclasses. I also used super to call
the parent constructor.

## How to Run

```bash
![Output](<output.png (2).png>)
javac *.java
java Main
```

## Output

![Output](docs/screenshots/output.png)

## Reflection

Inheritance helped me avoid writing the same code several times.
Overriding helped me change the behavior of each vehicle.
I also learned the difference between protected and default
access modifiers.
