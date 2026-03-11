# Student Management System (Java)

A simple **Student Management System** built using **Java and ArrayList**.
This project allows users to **add, search, remove, and display student records** through a menu-driven console program.

---

# Features

The program supports the following operations:

1. Add new student
2. Search student by **ID**
3. Search student by **Name**
4. Remove student by **ID**
5. Remove student by **Name**
6. Display all students

---

# Technologies Used

* Java
* ArrayList
* Object-Oriented Programming
* Scanner (for user input)

---

# Project Structure

```
Student_management
│
├── src
│   └── School
│       ├── student.java
│       └── Student_management.java
```

---

# Student Class

The **student class** stores student information:

```
id
name
marks
```

Each student object is created using a constructor. 

Example:

```
student s = new student(id, name, marks);
```

---

# Student Management Class

The **Student_management class** handles all operations such as:

* adding students
* searching students
* removing students
* displaying all students

Students are stored inside an **ArrayList**. 

Example:

```
ArrayList<student> students = new ArrayList<>();
```

---

# Example Menu

When the program runs:

```
-------------------Welcome-------------------

0  : Enter 0 to exit
1  : Enter 1 add new Student
2  : Enter 2 to search element by id
3  : Enter 3 to search element by name
4  : Enter 4 to remove element by id
5  : Enter 5 to remove element by Name
6  : Enter 6 to display all students
```

---

# Example Output

```
enter Id for new student :
1
enter Name for new student :
Rahul
enter Score for new student :
90

Student added successfully!
```

---

# Concepts Practiced

This project demonstrates:

* Classes and Objects
* Constructors
* ArrayList usage
* Searching data
* Removing elements
* Menu-driven programs
* Java packages

---

# Future Improvements

Possible improvements:

* Prevent duplicate student IDs
* Sort students by marks
* Save students to file or database
* Create a GUI using Java Swing or JavaFX
* Convert to a Spring Boot backend API

---

# Author

**Nihar Rajput**

