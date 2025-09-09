# Library Management System

## Overview

This is a simple console-based Library Management System implemented in Java. It allows users to manage books, members, and transactions such as borrowing and returning books. The project is designed with a modular structure, following object-oriented principles for better maintainability and scalability. It uses in-memory storage (HashMaps) for data handling, making it lightweight and easy to run without external dependencies.

Key features include:

- Adding books and members
- Borrowing and returning books with quantity tracking
- Searching for books and members
- Displaying available books

This project was refactored from initial code snippets to promote clean code practices, separation of concerns, and a professional folder structure.

## Folder Structure

```
LibraryManagementSystem/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── Book.java              # Represents a book with title, author, quantity
│   │   │   ├── Member.java            # Represents a library member with name and ID
│   │   │   ├── Transaction.java       # Tracks borrowing/returning with book, member, date
│   │   │   ├── Library.java           # Core logic: manages books, members, transactions
│   │   │   └── Main.java              # Entry point with user menu and prompts
│   │   └── resources/                         # (Optional: for config files, if needed later)
│   └── test/
│       └── java/                              # (For unit tests, e.g., BookTest.java)
└── README.md                                  # This file
```

All classes are organized under the `com.library` package for proper namespacing.

## Requirements

- Java Development Kit (JDK) 8 or higher
- Optional: Maven for build management (if using `pom.xml`)


## Setup

1. Clone or download the project repository.
2. Navigate to the project root directory.
3. If using Maven, run `mvn clean install` to build the project. Otherwise, compile manually.

## How to Run

1. Compile the Java files:
    - If not using Maven: From the `src/main/java/library` directory, run `javac *.java`.
    - With Maven: Run `mvn compile`.
2. Execute the application:
    - Run `java com.library.Main` from the compiled directory.
3. Interact with the console menu:
    - Choose options like displaying books, borrowing, returning, or searching.
    - Sample data (books and members) is pre-loaded in `Main.java` for demonstration.

Example output upon running:

```
Library Management System
1. Display Available Books
2. Borrow Book
3. Return Book
4. Search Book
5. Search Member
6. Exit
Choose an option: 
```


## Features in Detail

- **Display Available Books**: Lists all books with quantity > 0.
- **Borrow Book**: Reduces book quantity if available and records a transaction.
- **Return Book**: Increases book quantity.
- **Search Book/Member**: Retrieves details by title or ID.
- Error handling for invalid inputs, such as non-existent books or out-of-stock items.


## Future Enhancements

- Add persistence (e.g., save data to files or a database like SQLite).
- Implement overdue fines or transaction history.
- Extend to a GUI using Swing or JavaFX.
- Add unit tests in the `test` directory.


## Contributing

Feel free to fork the repository and submit pull requests for improvements. Ensure any changes follow Java best practices and include relevant updates to this README.

If you encounter issues or need expansions, reach out!