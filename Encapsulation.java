//31. Student Marks Protection

import java.util.Scanner;

class Student {
    private int mark;
    String name;

    Student(String name) {
        this.name = name;
    }

    public void updateMarks(int mark) {
        if (mark >= 0 && mark <= 100) {
            this.mark = mark;
        } else {
            System.out.println("Invalid Marks");
        }
    }

    public void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Mark: " + mark);
    }
}

public class StudentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Name: ");
        String name = sc.nextLine();

        Student s = new Student(name);

        System.out.print("Mark to set: ");
        int mark = sc.nextInt();

        s.updateMarks(mark);
        s.display();

        sc.close();
    }
}


//32. Employee Salary Management

import java.util.Scanner;

class Employee {
    private double salary;
    String name;

    Employee(String name) {
        this.name = name;
    }

    public void updateSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid Salary");
        }
    }

    public void display() {
        System.out.println("Employee: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class EmployeeSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Name: ");
        String name = sc.nextLine();

        Employee e = new Employee(name);

        System.out.print("Salary update: ");
        double salary = sc.nextDouble();

        e.updateSalary(salary);
        e.display();

        sc.close();
    }
}


//33. Mobile Battery Management

import java.util.Scanner;

class Mobile {
    private int battery;

    public void chargeBattery(int battery) {
        if (battery >= 0 && battery <= 100) {
            this.battery = battery;
        } else {
            System.out.println("Invalid Battery Percentage");
        }
    }

    public void displayBattery() {
        System.out.println("Battery Level: " + battery + "%");
    }
}

public class MobileBattery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Mobile m = new Mobile();

        System.out.print("Initial battery: ");
        int initial = sc.nextInt();

        m.chargeBattery(initial);

        System.out.print("Charge to: ");
        int charge = sc.nextInt();

        m.chargeBattery(charge);
        m.displayBattery();

        sc.close();
    }
}


//34. Product Price Management

import java.util.Scanner;

class Product {
    private double price;
    String name;

    Product(String name) {
        this.name = name;
    }

    public void updatePrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Invalid Price");
        }
    }

    public void display() {
        System.out.println("Product: " + name);
        System.out.println("Price: " + price);
    }
}

public class ProductPrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Product: ");
        String name = sc.nextLine();

        Product p = new Product(name);

        System.out.print("Price: ");
        double price = sc.nextDouble();

        p.updatePrice(price);
        p.display();

        sc.close();
    }
}


//35. Voting Eligibility System

import java.util.Scanner;

class Voter {
    String name;
    private int age;

    Voter(String name) {
        this.name = name;
    }

    public void updateAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Invalid Age");
        }
    }

    public void checkEligibility() {
        System.out.println("Voter Name: " + name);
        System.out.println("Age: " + age);

        if (age >= 18) {
            System.out.println("Eligible to Vote: Yes");
        } else {
            System.out.println("Eligible to Vote: No");
        }
    }
}

public class VotingEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Name: ");
        String name = sc.nextLine();

        Voter v = new Voter(name);

        System.out.print("Age: ");
        int age = sc.nextInt();

        v.updateAge(age);
        v.checkEligibility();

        sc.close();
    }
}