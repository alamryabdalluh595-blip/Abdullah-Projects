import java.util.Scanner;

class Calculator {
    double num1;
    double num2;

    void Add() {
        System.out.println("Addition: " + (num1 + num2));
    }

    void Subtract() {
        System.out.println("Subtraction: " + (num1 - num2));
    }

    void Multiply() {
        System.out.println("Multiplication: " + (num1 * num2));
    }

    void Divide() {
        if (num2 == 0) {
            System.out.println("Division: Cannot divide by zero!");
        } else {
            System.out.println("Division: " + (num1 / num2));
        }
    }

    void IsEqual() {
        if (num1 == num2) {
            System.out.println("IsEqual: true");
        } else {
            System.out.println("IsEqual: false");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Calculator calc = new Calculator();

        System.out.print("Enter first number: ");
        calc.num1 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        calc.num2 = scanner.nextDouble();

        System.out.println("\n--- Results ---");

        calc.Add();
        calc.Subtract();
        calc.Multiply();
        calc.Divide();
        calc.IsEqual();

        scanner.close();
    }
}
