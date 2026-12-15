// 1. Electricity Bill Calculator

import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Units: ");
        int units = sc.nextInt();

        int bill;

        if (units <= 100) {
            bill = units * 2;
        } else if (units <= 200) {
            bill = (100 * 2) + (units - 100) * 3;
        } else {
            bill = (100 * 2) + (100 * 3) + (units - 200) * 5;
        }

        System.out.println("Electricity Bill: Rs. " + bill);

        sc.close();
    }
}

// 2. Student Grade Calculator


import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Maths: ");
        int maths = sc.nextInt();

        System.out.print("Science: ");
        int science = sc.nextInt();

        System.out.print("English: ");
        int english = sc.nextInt();

        System.out.print("Computer: ");
        int computer = sc.nextInt();

        System.out.print("Tamil: ");
        int tamil = sc.nextInt();

        int total = maths + science + english + computer + tamil;
        double average = total / 5.0;

        String grade;
        String result;

        if (maths < 35 || science < 35 || english < 35 ||
            computer < 35 || tamil < 35) {
            grade = "Fail";
            result = "Fail";
        } else {
            if (average >= 90) {
                grade = "A";
            } else if (average >= 80) {
                grade = "B";
            } else if (average >= 70) {
                grade = "C";
            } else if (average >= 50) {
                grade = "D";
            } else {
                grade = "Fail";
            }

            result = grade.equals("Fail") ? "Fail" : "Pass";
        }

        System.out.println("Total: " + total);
        System.out.println("Average: " + (int)average);
        System.out.println("Grade: " + grade);
        System.out.println("Result: " + result);

        sc.close();
    }
}

// 3. Three Number Comparison


import java.util.Scanner;

public class ThreeNumberComparison {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("A = ");
        int a = sc.nextInt();

        System.out.print("B = ");
        int b = sc.nextInt();

        System.out.print("C = ");
        int c = sc.nextInt();

        int largest, smallest;

        if (a > b && a > c) {
            largest = a;
        } else if (b > c) {
            largest = b;
        } else {
            largest = c;
        }

        if (a < b && a < c) {
            smallest = a;
        } else if (b < c) {
            smallest = b;
        } else {
            smallest = c;
        }

        System.out.println("Largest: " + largest);
        System.out.println("Smallest: " + smallest);

        sc.close();
    }
}

// 4. ATM Withdrawal Validation

import java.util.Scanner;

public class ATMWithdrawal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int balance = 10000;

        System.out.print("Withdrawal: ");
        int withdrawal = sc.nextInt();

        if (withdrawal <= 0) {
            System.out.println("Invalid Withdrawal");
        } else if (withdrawal % 100 != 0) {
            System.out.println("Amount must be in multiples of 100");
        } else if (withdrawal > balance) {
            System.out.println("Insufficient Balance");
        } else {
            balance = balance - withdrawal;

            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);
        }

        sc.close();
    }
}

// 5. Triangle Type Checker


import java.util.Scanner;

public class TriangleChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("A = ");
        int a = sc.nextInt();

        System.out.print("B = ");
        int b = sc.nextInt();

        System.out.print("C = ");
        int c = sc.nextInt();

        if (a <= 0 || b <= 0 || c <= 0 ||
            a + b <= c || a + c <= b || b + c <= a) {

            System.out.println("Invalid Triangle");

        } else {
            System.out.println("Valid Triangle");

            if (a == b && b == c) {
                System.out.println("Type: Equilateral");
            } else if (a == b || b == c || a == c) {
                System.out.println("Type: Isosceles");
            } else {
                System.out.println("Type: Scalene");
            }
        }

        sc.close();
    }
}
