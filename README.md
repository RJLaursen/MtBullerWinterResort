# Mt Buller Winter Resort Management System

A desktop resort management application built with **Java** and **Java Swing**. The application allows users to manage customers, accommodation bookings, and ski travel packages through a graphical user interface.

This project demonstrates object-oriented programming, desktop application development, event-driven programming, object serialization, and file-based data persistence.

---

## Screenshots

### Resort Management Interface

The application provides a tab-based graphical interface for managing accommodations, customers, and travel packages.

<p align="center">
  <img src="docs/screenshots/01-main-interface.png" width="700">
</p>

---

### Customer Management

Users can create, view, delete, save, and load customer records.

<p align="center">
  <img src="docs/screenshots/02-customer-management.png" width="700">
</p>

---

### Accommodation Management

The accommodation tab allows users to view all resort accommodation options and filter available accommodation.

<p align="center">
  <img src="docs/screenshots/03-accommodation-management.png" width="700">
</p>

---

### Travel Package Creation

Users can create travel packages by assigning customers, accommodation, lift passes, and ski lessons.

<p align="center">
  <img src="docs/screenshots/04-travel-package.png" width="700">
</p>

---

## Features

### Customer Management

* Create customer profiles
* Assign skiing skill levels
* View customer information
* Delete customers
* Save and load customer data using object serialization

### Accommodation Management

* View available resort accommodation
* Display all accommodation options
* Track accommodation availability after bookings

### Travel Package Management

* Create customer travel packages
* Assign accommodation bookings
* Add lift passes
* Add ski lessons
* Calculate total package costs
* Save and load travel package data

---

## Technology Stack

| Technology | Purpose |
| ---------- | ------- |
| Java | Core application development |
| Java Swing | Graphical user interface |
| Object-Oriented Programming | Application structure and class design |
| Java Serialization | Saving and loading application data |
| Git | Version control |

---

## Application Design

The application follows an object-oriented design consisting of separate classes representing the main components of the resort system.

```text
ResortGUI
    │
    ├── Customer
    │
    ├── Accommodation
    │
    └── TravelPackage
```

---

## Project Structure

```text
MtBullerWinterResort
│
├── src
│   ├── Accommodation.java
│   ├── Customer.java
│   ├── TravelPackage.java
│   └── ResortGUI.java
│
├── docs
│   └── screenshots
│
├── .gitignore
└── README.md
```

---

## Installation

### Prerequisites

* Java Development Kit (JDK) 11 or later

### Clone the repository

```bash
git clone https://github.com/RJLaursen/MtBullerWinterResort.git
cd MtBullerWinterResort
```

---

## Running the Application

Compile the Java files:

```bash
javac src/*.java
```

Run the application:

```bash
java -cp src ResortGUI
```

The application will launch the resort management graphical interface.

---

## Future Improvements

Potential future enhancements include:

* Replace manual ID input with customer selection dropdowns
* Improve GUI layout using modern Java UI frameworks
* Introduce a database backend for persistent storage
* Add automated unit testing
* Implement additional resort management features

---

## Learning Outcomes

This project provided practical experience with:

* Object-oriented programming principles
* Java Swing GUI development
* Event-driven programming
* Class relationships and object interaction
* File input/output and serialization
* User input validation
* Desktop application development

---

## License

This repository is provided for portfolio and educational purposes.
