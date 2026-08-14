# Hotel Reservation System

## Project Overview

Hotel Reservation System is a console-based Java application developed to manage hotel rooms and customer reservations.

The system allows users to view rooms, check room availability, book rooms, view reservation details, calculate the total bill, and cancel reservations.

## Features

- View all hotel rooms
- Check available rooms
- Book a hotel room
- Enter guest name and phone number
- Enter number of nights
- Generate a unique reservation ID
- Calculate total bill
- View all reservations
- View reservation details using Reservation ID
- Cancel a reservation
- Make the cancelled room available again
- Exit the application

## Room Details

Single Rooms:
- Room 101 - Rs.1500 per night
- Room 102 - Rs.1500 per night
- Room 103 - Rs.1500 per night

Double Rooms:
- Room 201 - Rs.2500 per night
- Room 202 - Rs.2500 per night
- Room 203 - Rs.2500 per night

Deluxe Rooms:
- Room 301 - Rs.4000 per night
- Room 302 - Rs.4000 per night

Suite Rooms:
- Room 401 - Rs.6000 per night
- Room 402 - Rs.6000 per night

## Technologies Used

- Java
- ArrayList
- Scanner
- Object-Oriented Programming

## Classes

### Room

The Room class stores room number, room type, price, and availability status.

### Reservation

The Reservation class stores reservation ID, guest name, phone number, room number, room type, price, and number of nights.

It also calculates the total bill.

### HotelReservationSystem

The HotelReservationSystem class manages the complete hotel reservation system.

## Main Menu

1. View All Rooms
2. Check Room Availability
3. Book a Room
4. View Reservations
5. View Reservation Details
6. Cancel Reservation
7. Exit

## Billing

Total Bill = Room Price × Number of Nights

For example:

Room Price = Rs.4000
Number of Nights = 3

Total Bill = Rs.12000

## Reservation ID

The first reservation starts from Reservation ID 1001.

A new Reservation ID is automatically generated for each booking.

## How to Run

1. Open the project in VS Code.
2. Open HotelReservationSystem.java.
3. Open the terminal.
4. Compile the program:

javac HotelReservationSystem.java

5. Run the program:

java HotelReservationSystem

6. Follow the options shown in the menu.

## Project Purpose

The purpose of this project is to develop a simple hotel reservation system using Java and understand concepts such as classes, objects, constructors, ArrayList, methods, loops, conditional statements, switch statements, and user input.

## Author

Kumari shiwani
