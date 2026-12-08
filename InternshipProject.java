
public class InternshipProject {

    // 1. Student Class
    static class Student {
        private String name;
        private double marks;
        private int rollNumber;

        Student(String name, double marks, int rollNumber) {
            this.name = name;
            this.marks = marks;
            this.rollNumber = rollNumber;
        }

        void displayInfo() {
            System.out.println("Name: " + name);
            System.out.println("Marks: " + marks);
            System.out.println("Roll Number: " + rollNumber);
        }
    }

    // 2. Inheritance
    static class Vehicle {
        void start() {
            System.out.println("Vehicle is starting.");
        }

        void displayType() {
            System.out.println("This is a vehicle.");
        }
    }

    static class Car extends Vehicle {
        @Override
        void displayType() {
            System.out.println("This is a car.");
        }
    }

    static class Bike extends Vehicle {
        @Override
        void displayType() {
            System.out.println("This is a bike.");
        }
    }

    // 3. Encapsulation
    static class BankAccount {
        private String accountHolder;
        private double balance;

        BankAccount(String name, double balance) {
            this.accountHolder = name;
            this.balance = balance;
        }

        void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposited: " + amount);
            } else {
                System.out.println("Invalid amount.");
            }
        }

        void withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("Invalid amount.");
            } else if (amount > balance) {
                System.out.println("Insufficient balance.");
            } else {
                balance -= amount;
                System.out.println("Withdrawn: " + amount);
            }
        }

        void displayBalance() {
            System.out.println("Account Holder: " + accountHolder);
            System.out.println("Balance: " + balance);
        }
    }

    // 4. Interface
    interface Shape {
        double area();
        double perimeter();
    }

    static class Circle implements Shape {
        double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        public double area() {
            return Math.PI * radius * radius;
        }

        public double perimeter() {
            return 2 * Math.PI * radius;
        }
    }

    // 5. Polymorphism
    static class Calculator {
        int add(int a, int b) {
            return a + b;
        }

        int add(int a, int b, int c) {
            return a + b + c;
        }
    }

    static class Animal {
        void sound() {
            System.out.println("Animal makes a sound.");
        }
    }

    static class Dog extends Animal {
        @Override
        void sound() {
            System.out.println("Dog barks.");
        }
    }

    // 6. Abstraction
    static abstract class User {
        String name;
        int userId;

        User(String name, int userId) {
            this.name = name;
            this.userId = userId;
        }

        abstract void displayRole();
    }

    static class StudentUser extends User {
        StudentUser(String name, int userId) {
            super(name, userId);
        }

        void displayRole() {
            System.out.println("User Role: Student");
        }
    }

    // 7. Library Management System
    static class Book {
        int id;
        String title;
        String author;
        boolean borrowed;

        Book(int id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.borrowed = false;
        }

        void displayBook() {
            System.out.println(id + " | " + title + " | "
                    + author + " | "
                    + (borrowed ? "Borrowed" : "Available"));
        }
    }

    static class Library {
        Book[] books = new Book[10];
        int count = 0;

        void addBook(Book book) {
            if (count < books.length) {
                books[count++] = book;
                System.out.println("Book added successfully.");
            } else {
                System.out.println("Library is full.");
            }
        }

        void showBooks() {
            for (int i = 0; i < count; i++) {
                books[i].displayBook();
            }
        }

        void borrowBook(int id, User user) {
            for (int i = 0; i < count; i++) {
                if (books[i].id == id) {
                    if (!books[i].borrowed) {
                        books[i].borrowed = true;
                        System.out.println(user.name
                                + " borrowed " + books[i].title);
                    } else {
                        System.out.println("Book already borrowed.");
                    }
                    return;
                }
            }
            System.out.println("Book not found.");
        }

        void returnBook(int id) {
            for (int i = 0; i < count; i++) {
                if (books[i].id == id) {
                    if (books[i].borrowed) {
                        books[i].borrowed = false;
                        System.out.println("Book returned successfully.");
                    } else {
                        System.out.println("Book was not borrowed.");
                    }
                    return;
                }
            }
            System.out.println("Book not found.");
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        System.out.println("===== STUDENT DETAILS =====");
        Student s = new Student("Annapurna", 92.5, 101);
        s.displayInfo();

        System.out.println("\n===== INHERITANCE =====");
        Vehicle car = new Car();
        Vehicle bike = new Bike();

        car.start();
        car.displayType();
        bike.displayType();

        System.out.println("\n===== BANK ACCOUNT =====");
        BankAccount account = new BankAccount("Annapurna", 5000);
        account.deposit(1500);
        account.withdraw(1000);
        account.displayBalance();

        System.out.println("\n===== INTERFACE =====");
        Shape circle = new Circle(5);
        System.out.printf("Area: %.2f%n", circle.area());
        System.out.printf("Perimeter: %.2f%n", circle.perimeter());

        System.out.println("\n===== POLYMORPHISM =====");
        Calculator calc = new Calculator();

        System.out.println("Addition of 2 numbers: "
                + calc.add(10, 20));

        System.out.println("Addition of 3 numbers: "
                + calc.add(10, 20, 30));

        Animal animal = new Dog();
        animal.sound();

        System.out.println("\n===== ABSTRACTION =====");
        User user = new StudentUser("Annapurna", 101);
        user.displayRole();

        System.out.println("\n===== LIBRARY MANAGEMENT =====");
        Library library = new Library();

        library.addBook(new Book(1, "Java Programming",
                "James Gosling"));

        library.addBook(new Book(2, "Python Basics",
                "Guido van Rossum"));

        System.out.println("\nBook List:");
        library.showBooks();

        System.out.println("\nBorrowing Book:");
        library.borrowBook(1, user);

        System.out.println("\nReturning Book:");
        library.returnBook(1);

        System.out.println("\nFinal Book List:");
        library.showBooks();

        System.out.println("\n===== PROJECT COMPLETED =====");
    }
}
