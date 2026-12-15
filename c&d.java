//26. Employee Management

class Employee {
    String name;
    int id;
    double salary;

    Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Salary: " + salary);
        System.out.println();
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {

        Employee e1 = new Employee("Arun", 101, 18000);
        Employee e2 = new Employee("Kumar", 102, 22000);
        Employee e3 = new Employee("Priya", 103, 25000);

        e1.display();
        e2.display();
        e3.display();
    }
}


//27. Rectangle Calculator

import java.util.Scanner;

class Rectangle {
    int length;
    int breadth;

    Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    int calculateArea() {
        return length * breadth;
    }

    int calculatePerimeter() {
        return 2 * (length + breadth);
    }
}

public class RectangleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Length: ");
        int l = sc.nextInt();

        System.out.print("Breadth: ");
        int b = sc.nextInt();

        Rectangle r = new Rectangle(l, b);

        System.out.println("Area: " + r.calculateArea());
        System.out.println("Perimeter: " + r.calculatePerimeter());

        sc.close();
    }
}


//28. Car Details

class Car {
    String brand;
    String model;
    double price;

    Car(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println();
    }
}

public class CarDetails {
    public static void main(String[] args) {

        Car c1 = new Car("Toyota", "Fortuner", 3500000);
        Car c2 = new Car("Hyundai", "Creta", 1500000);
        Car c3 = new Car("BMW", "X5", 9500000);

        c1.display();
        c2.display();
        c3.display();

        Car highest = c1;

        if (c2.price > highest.price) {
            highest = c2;
        }

        if (c3.price > highest.price) {
            highest = c3;
        }

        System.out.println("Highest Priced Car:");
        highest.display();
    }
}


//29. Product Management

class Product {
    String name;
    int id;
    double price;
    int quantity;

    Product(String name, int id, double price, int quantity) {
        this.name = name;
        this.id = id;
        this.price = price;
        this.quantity = quantity;
    }

    double calculateValue() {
        return price * quantity;
    }

    void display() {
        System.out.println("Product: " + name);
        System.out.println("Product ID: " + id);
        System.out.println("Product Value: " + calculateValue());
        System.out.println();
    }
}

public class ProductManagement {
    public static void main(String[] args) {

        Product p1 = new Product("Pen", 101, 10, 5);
        Product p2 = new Product("Book", 102, 50, 3);
        Product p3 = new Product("Bag", 103, 500, 2);

        p1.display();
        p2.display();
        p3.display();
    }
}


//30. Library Book Management

class Book {
    String title;
    String author;
    int bookId;
    boolean available;

    Book(String title, String author, int bookId) {
        this.title = title;
        this.author = author;
        this.bookId = bookId;
        this.available = true;
    }

    void issueBook() {
        if (available) {
            available = false;
            System.out.println("Book Issued Successfully");
        } else {
            System.out.println("Book is Already Issued");
        }
    }

    void returnBook() {
        if (!available) {
            available = true;
            System.out.println("Book Returned Successfully");
        } else {
            System.out.println("Book is Already Available");
        }
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Book ID: " + bookId);
        System.out.println("Availability: " +
            (available ? "Yes" : "No"));
    }
}

public class LibraryManagement {
    public static void main(String[] args) {

        Book b = new Book("Java Programming", "James Gosling", 101);

        b.issueBook();
        b.returnBook();
        b.display();
    }
}