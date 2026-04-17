# Student Management System (Hibernate)

## Description

A Java console-based application that uses Hibernate ORM and HQL to manage student records. The system supports basic CRUD operations along with search and sorting features.

## Features

* Add, view, update, and delete student records
* Search students by name, city, or age range
* Sort students by age or score
* Input validation and exception handling

## Technologies Used

* Java
* Hibernate ORM (HQL)
* Oracle Database
* Maven

## How to Run

1. Clone the repository:
   git clone https://github.com/akhilar97-raw/student-management-hibernate.git

2. Open the project in Eclipse or any IDE that supports Maven.

3. Configure the database in `hibernate.cfg.xml`:

   * Set correct username and password
   * Ensure Oracle database is running

4. Create the required sequence in Oracle:
   CREATE SEQUENCE student_seq START WITH 1 INCREMENT BY 1;

5. Update Maven dependencies:
   Right click project → Maven → Update Project

6. Run the application:

   * Open `MainApp.java`
   * Run as Java Application

7. Use the console menu to perform operations.
