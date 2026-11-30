# 🚖 Cab Fare Calculator

A Java-based Cab Fare Calculator developed using Object-Oriented Programming concepts and MySQL database connectivity.

## 📌 Project Overview

The Cab Fare Calculator is a console-based application that manages cab booking operations, driver registration, vehicle registration, customer details, and fare calculation.

## ✨ Features

- Driver Registration
- Vehicle Registration
- Customer Registration
- Cab Booking
- Automatic Fare Calculation
- Trip Status Management
- MySQL Database Connectivity
- Exception Handling

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- JDBC
- MySQL
- Eclipse IDE

## 📂 Project Structure

```text
Cab_Fare_Calculator/
│
├── src/
│   └── com.cabfare/
│       ├── config/
│       ├── dao/
│       ├── exception/
│       ├── main/
│       ├── model/
│       ├── test/
│       └── service/
│
├── README.md
└── .gitignore
```

## 💰 Fare Calculation

The fare is calculated using:

Total Fare = Base Fare + (Distance × Per KM Rate) + (Waiting Time × Waiting Charge)

Example:

- Base Fare: ₹80
- Distance: 10 KM
- Per KM Rate: ₹15
- Waiting Time: 5 Minutes
- Waiting Charge: ₹2 per minute

Total Fare = ₹80 + ₹150 + ₹10 = ₹240

## 🗄️ Database

The project uses MySQL for storing and managing application data.

Database Name: `cab_fare_db`

JDBC is used to establish connectivity between Java and MySQL.

## ▶️ How to Run

1. Install Java JDK.
2. Install MySQL Server.
3. Create the required database.
4. Configure your database credentials using environment variables.
5. Add MySQL Connector/J to the project build path.
6. Open the project in Eclipse.
7. Run the main Java class.

## 👨‍💻 Project Information

**Project:** Cab Fare Calculator  
**Language:** Java  
**Database:** MySQL  
**Connectivity:** JDBC  
**IDE:** Eclipse
