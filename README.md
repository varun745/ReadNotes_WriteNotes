# Java File Handling – Notes Writer & Reader

## Overview

This project demonstrates basic file handling in Java using `FileWriter`, `FileReader`, and `BufferedReader`. It allows users to write notes to a file and read them back efficiently.

The program is divided into two parts:

* Writing data to a file
* Reading data from a file

---

## Features

* Write multiple lines of text into a file
* Read file content line by line
* Simple and clean implementation
* Exception handling for safe file operations

---

## Technologies Used

* Java (Core Java)
* File Handling (`java.io` package)

---

## Project Structure

```
├── WriteNotes.java   // Writes notes to a file
├── ReadNotes.java    // Reads notes from the file
├── notes.txt         // Generated file storing notes
```

---

## How to Run

### 1. Compile the files

```bash
javac WriteNotes.java
javac ReadNotes.java
```

### 2. Run the writer program

```bash
java WriteNotes
```

This will create a file named `notes.txt` and write data into it.

### 3. Run the reader program

```bash
java ReadNotes
```

This will display the content of `notes.txt` on the console.

---

## Key Concepts

* **FileWriter**: Used to write character data into a file
* **FileReader**: Used to read character data from a file
* **BufferedReader**: Improves reading efficiency by reading text line by line
* **Exception Handling**: Ensures smooth execution and error management

---

## Notes

* If `notes.txt` does not exist, it will be created automatically during write operation
* Running the writer again will overwrite existing content unless append mode is used
* Always close streams to prevent memory leaks

---

## Future Improvements

* Add append mode for writing data without overwriting
* Combine both functionalities into a menu-driven CLI application
* Implement a full Notes Manager with CRUD operations
* Add user input support for dynamic note writing

---

## License

This project is open-source and free to use for learning and educational purposes.

---

## Author

Developed as a basic demonstration of Java File Handling concepts.
