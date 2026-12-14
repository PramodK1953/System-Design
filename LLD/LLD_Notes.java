/*
LOW-LEVEL DESIGN (LLD)
=====================
Low-Level Design focuses mainly on the classes and objects within a system.

Design flow
-----------
High-Level Design (HLD) -> Low-Level Design (LLD) -> Actual Code

Goals of LLD
------------
- Write clean code.
- Make code flexible and maintainable.
- Make code easy to test.


DESIGN PATTERNS
===============
Design patterns are reusable solutions to common design problems. They help
avoid reinventing the wheel.

There are three categories of design patterns:
- Creational
- Structural
- Behavioral

Creational patterns
-------------------
Creational patterns deal with how objects are created. 
They include:

- Singleton
- Builder
- Factory Method
- Abstract Factory
- Object Pool
- Prototype

Structural patterns
-------------------
Structural patterns focus on how classes and objects are arranged and
connected so they can work together to solve larger problems flexibly.
This is like creating the system's skeleton by defining how its parts fit
together.
They include:

- Decorator
- Proxy
- Composite
- Adapter
- Bridge
- Facade
- Flyweight

Behavioral patterns
-------------------
Behavioral patterns focus on how classes and objects interact and communicate
with each other. 
Like in above Structural pattern we created the skeleton of the system,
but how that skeleton behaves (coordination, responsibility, interaction) is all guided by
Behavioral pattern.
They include:

- State
- Strategy
- Observer
- Chain of Responsibility
- Template
- Iterator
- Interpreter
- Command
- Visitor
- Mediator
- Memento
- Null Object


Has-A vs Is-A Relationship
-----------------------

Has-A Relationship
-----------------
- Has-A relationship is also known as Association. 
It is a relationship where one class contains a reference to another class. 
For example, a Car HAS An Engine. This means that the Car class has a reference to the Engine class. 
This is a "Has-A" relationship.
Association can be of two types:
   1. Aggregation: It is a weak association where the existence of the contained object is not dependent 
      on the existence of the container object. 
      For example, a Library HAS Books.
   */
      public class Library {
         private List<Book> books;
      }
   /*
   2. Composition
      Composition is a strong association where the existence of the contained
      object depends on the existence of the container object. For example, a
      House HAS Rooms. If the House is destroyed, the Rooms will also be destroyed.
   */
      public class House {
         List<Rooms> rooms;
         // Also takes care of creating and managing Room objects.
         public House() {
            rooms = new ArrayList<>();
            rooms.add(new Room("Living Room"));
            rooms.add(new Room("Bedroom"));
         }
      }   
   /*

Is-A Relationship
-----------------
- An Is-A relationship is also known as inheritance. It is a relationship in
which one class is a subtype of another class. For example, a Toyota IS A
type of Car. This means that the Toyota class inherits from the Car class.
This is an Is-A relationship.
*/
