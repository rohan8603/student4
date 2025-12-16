# Student Information System (Java)

A **menu-driven console-based Student Information System** developed using **Core Java**. The application uses the **Scanner** class for user interaction and an **ArrayList** for in-memory data persistence. Users can perform full **CRUD operations** (Create, Read, Update, Delete) on student records with proper validation and formatted output.

---

## 📌 Project Requirements (Satisfied)

- Create a **Student** class with attributes: `name`, `age`, `grade`, `studentId`, `contact`
- Implement **data validation**:
  - Age must be a **positive number (> 0)**
  - Grade must be within **0–100**
- Create a **menu-driven interface** using **Scanner** for user interaction
- Add functionality to **add, view, update, and delete** student records
- Implement **search** by **Student ID or Name**
- Format output with **proper alignment and readability**
- Add **basic error handling** for invalid inputs
- Implement **data persistence** using **ArrayList**

---

## 🛠 Technologies Used

- Java (JDK 8+)
- Core Java
- Object-Oriented Programming (Encapsulation)
- ArrayList
- Scanner

---

## 📂 Project Structure

```
StudentInformationSystem
│
├── StudentInformationSystem.java
└── README.md
```

---

## ▶️ How to Run

1. Compile the program:
   ```bash
   javac StudentInformationSystem.java
   ```

2. Run the application:
   ```bash
   java StudentInformationSystem
   ```


## 📋 Menu (Scanner-Based, Menu-Driven)
===== STUDENT INFORMATION SYSTEM =====
1. Add Student
2. View All Students
3. Search Student (ID / Name)
4. Update Student
5. Delete Student
6. Exit


The menu runs in a loop and accepts user choices using the **Scanner** class.


## 🧪 Sample Output

```
ID         Name            Age   Grade   Contact
------------------------------------------------------------
ST101      Rohan Rana      20    88.50   9876543210
```


## 🎯 Learning Outcomes

- Implementing a **menu-driven program** using Scanner
- Applying **OOP principles** in Java
- Performing **CRUD operations** using ArrayList
- Input validation and exception handling
- Producing clean, formatted console output


## 🚀 Future Enhancements

- File handling for permanent data storage
- GUI using Java Swing / JavaFX
- Database integration (MySQL)


## 👨‍💻 Author

**Rohan kumar**  
B.Tech Student | Java Developer
