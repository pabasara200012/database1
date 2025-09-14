# Student Management System

A Java-based console application for managing student records using MySQL database.

## Features

- Add new students
- View all students
- View student by ID
- Update student information
- Delete student records
- MySQL database integration for persistent storage

## Prerequisites

- Java JDK 21
- MySQL Server
- Maven

## Technologies Used

- Java
- MySQL
- JDBC
- Maven

## Getting Started

1. Clone this repository:
```bash
git clone [your-repository-url]
```

2. Create a MySQL database and update the connection details in `DatabaseConnection.java`

3. Build the project:
```bash
mvn clean package
```

4. Run the application:
```bash
java -jar target/database1-1.0-SNAPSHOT.jar
```

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── org/
│   │       └── example/
│   │           ├── Main.java
│   │           ├── dao/
│   │           │   └── StudentDAO.java
│   │           ├── model/
│   │           │   └── Student.java
│   │           └── util/
│   │               └── DatabaseConnection.java
│   └── resources/
└── test/
    └── java/
```

## Usage

The application provides a console-based menu with the following options:

1. Add Student - Add a new student record
2. View All Students - Display all student records
3. View Student by ID - Search and display a specific student
4. Update Student - Modify existing student information
5. Delete Student - Remove a student record
6. Exit - Close the application

## Contributing

Feel free to fork this project and submit pull requests for any improvements.

## License

This project is open source and available under the [MIT License](LICENSE).
