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


SOLID Principles
================
SOLID is an acronym for five design principles that help developers create
software that is easy to maintain and extend. These principles are:

Advantages of following these Principles:
- Avoid Duplicate code
- Easy to maintain
- Easy to understand
- Flexible software
- Reduce Complexity

1. Single Responsibility Principle (SRP): A class should have only one reason to change, meaning it should have only one responsibility.
   Advantages:
   - Easy to maintain
   - Easy to understand 
   For example, consider a marker:
*/   

    class Marker {
        String name;
        String color;
        int year;
        int price;

        public Marker(String name, String color, int year, int price) {
            this.name = name;
            this.color = color;
            this.year = year;
            this.price = price;
        }
    }

   //  Example 1: SRP is not followed
   //  ------------------------------
   //  In this example, Invoice handles invoice data and total calculation, as
   //  well as printing and saving the invoice to the database:

    class Invoice {
        private Marker marker;
        private int quantity;

        public Invoice(Marker marker, int quantity) {
            this.marker = marker;
            this.quantity = quantity;
        }

        public int calculateTotal() {
            return marker.price * quantity;
        }

        public void printInvoice() {
            // Print the invoice.
        }

        public void saveToDB() {
            // Save the invoice data to the database.
        }
    }

   //  The Invoice class has more than one responsibility and therefore more than
   //  one reason to change. If the invoice's print format changes, Invoice must
   //  change. If the database saving process changes, Invoice must change too.
   //  This means the Single Responsibility Principle is not followed.

   //  Example 2: SRP is followed
   //  --------------------------
   //  Keep invoice data and total calculation in Invoice, and move printing and
   //  database saving into their own classes:

    class Invoice {
        private Marker marker;
        private int quantity;

        public Invoice(Marker marker, int quantity) {
            this.marker = marker;
            this.quantity = quantity;
        }

        public int calculateTotal() {
            return marker.price * quantity;
        }
    }

    class InvoiceDao {
        private Invoice invoice;

        public InvoiceDao(Invoice invoice) {
            this.invoice = invoice;
        }

        public void saveToDB() {
            // Save the invoice data to the database.
        }
    }

    class InvoicePrinter {
        private Invoice invoice;

        public InvoicePrinter(Invoice invoice) {
            this.invoice = invoice;
        }

        public void print() {
            // Print the invoice.
        }
    }

   //  Now printing and database saving are handled separately. A change to the
   //  print format can be made in InvoicePrinter, while a change to database
   //  saving can be made in InvoiceDao. These responsibilities can change
   //  independently without requiring changes to the Invoice class.
/*   

2. Open/Closed Principle (OCP): Software entities should be open for extension but closed for modification.

3. Liskov Substitution Principle (LSP): Objects of a superclass should be replaceable with objects of a subclass without affecting the correctness of the program.
4. Interface Segregation Principle (ISP): Clients should not be forced to depend on interfaces they do not use.
5. Dependency Inversion Principle (DIP): High-level modules should not depend on low-level modules. Both should depend on abstractions. Abstractions should not depend on details. Details should depend on abstractions.

*/
