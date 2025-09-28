Design Patterns Project

This project demonstrates six different software design patterns (two Behavioral, two Creational, two Structural) using simple Java console applications.
Each example includes a real-world use case to help understand when and how each pattern is useful.
##############################################################################################################################################################

🧩 BEHAVIORAL DESIGN PATTERNS


1️⃣ Cricket Score Updater – Observer Pattern

Use Case
A console application that updates and broadcasts live cricket scores. Whenever the score changes, all registered displays automatically receive the new information.

Design Pattern
Observer Pattern creates a one-to-many relationship between a subject and its observers. When the subject (score updater) changes, all observers are notified.

Relation to the Use Case

Subject: WeatherStation (in code, but behaves like a cricket score updater) maintains the score/state.

Observers: WeatherDisplay objects automatically receive updates.

Key Classes

WeatherStation – Maintains the current score/weather and notifies observers.

WeatherDisplay – Displays the latest update when notified.

Observer – Interface for all observers.

MainObserver – Entry point to run the demo.
**************************************************************************************************************************************************************

2️⃣ Shopping Cart Payment – Strategy Pattern

Use Case
An online shopping cart that can switch between different payment methods (Credit Card or PayPal) at runtime.

Design Pattern
Strategy Pattern defines a family of algorithms (payment methods), encapsulates each one, and lets the algorithm vary independently from clients that use it.

Relation to the Use Case

Context: ShoppingCart uses a PaymentStrategy to perform checkout.

Strategies: CreditCardPayment, PayPalPayment.

Key Classes

PaymentStrategy – Interface for payment methods.

CreditCardPayment, PayPalPayment – Concrete strategies.

ShoppingCart – Context that calls the selected strategy.

MainStrategy – Runs the demo.
##############################################################################################################################################################
⚒️ CREATIONAL DESIGN PATTERNS

3️⃣ Application Logger – Singleton Pattern

Use Case
A global logger that ensures only one logging instance is used throughout the application.

Design Pattern
Singleton Pattern ensures a class has only one instance and provides a global point of access to it.

Relation to the Use Case

Only one Logger instance exists to log messages across the app.

Key Classes

Logger – Singleton class with a private constructor and getInstance() method.

MainSingleton – Demonstrates logging from different references (which point to the same object).
**************************************************************************************************************************************************************

4️⃣ Vehicle Factory – Factory Pattern

Use Case
A console vehicle system that can create and operate different types of vehicles (Car or Bike) without exposing creation logic.

Design Pattern
Factory Pattern defines an interface for creating objects but lets subclasses decide which class to instantiate.

Relation to the Use Case

Factory: VehicleFactory creates Car or Bike objects based on input.

Key Classes

Vehicle – Interface for all vehicles.

Car, Bike – Concrete implementations.

VehicleFactory – Factory that creates vehicle instances.

MainFactory – Runs the demo.
##############################################################################################################################################################
🏗️ STRUCTURAL DESIGN PATTERNS

5️⃣ Payment Gateway Adapter – Adapter Pattern

Use Case
Integrating a new payment gateway with an existing old payment interface without changing client code.

Design Pattern
Adapter Pattern allows incompatible interfaces to work together by wrapping the new system inside an adapter.

Relation to the Use Case

Old Interface: OldPayment

New System: NewPaymentGateway

Adapter: PaymentAdapter bridges the two.

Key Classes

OldPayment – Legacy payment interface.

NewPaymentGateway – New implementation.

PaymentAdapter – Adapter converting old calls to new API.

MainAdapter – Entry point.
**************************************************************************************************************************************************************

6️⃣ Coffee Customizer – Decorator Pattern

Use Case
A coffee ordering system where extra ingredients (milk, sugar) can be added dynamically to a basic coffee.

Design Pattern
Decorator Pattern attaches additional responsibilities to an object dynamically, providing a flexible alternative to subclassing.

Relation to the Use Case

Component: Coffee

Concrete Component: SimpleCoffee

Decorators: MilkDecorator, SugarDecorator wrap the component to add new features.

Key Classes

Coffee – Base interface.

SimpleCoffee – Basic coffee.

MilkDecorator, SugarDecorator – Add-ons that extend behavior.

MainDecorator – Demonstrates combining multiple decorators.
##############################################################################################################################################################

How to run:

# Compile all files
javac -d bin src/behavioral/*.java src/creational/*.java src/structural/*.java

# Run any example
java -cp bin behavioral.MainObserver
java -cp bin behavioral.MainStrategy
java -cp bin creational.MainSingleton
java -cp bin creational.MainFactory
java -cp bin structural.MainAdapter
java -cp bin structural.MainDecorator
**************************************************************************************************************************************************************

📂 Repository Structure

DesignPatternsProject/
├─ src/
│  ├─ behavioral/
│  │   MainObserver.java
│  │   MainStrategy.java
│  ├─ creational/
│  │   MainSingleton.java
│  │   MainFactory.java
│  └─ structural/
│      MainAdapter.java
│      MainDecorator.java
└─ bin/        # Compiled .class files
##############################################################################################################################################################
