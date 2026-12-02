import java.util.Scanner;

public class Calculator {
    public static double addition(double num1, double num2) {
        return num1 + num2;
    }

    public static double subtraction(double num1, double num2) {
        return num1 - num2;
    }

    public static double multiplication(double num1, double num2) {
        return num1 * num2;
    }

    public static double division(double num1, double num2) {
        return num1 / num2;
    }

    public static void printExitMessage() {
        System.out.println("Thank You For Playing");
    }

    public static void main(String[] args) {
        int option = 1;
        while (option != 5) {
            Scanner sc = new Scanner(System.in);
            System.out.println("*****Calculator*****");
            System.out.println("*****1.Addition*****");
            System.out.println("*****2.Subtraction*****");
            System.out.println("*****3.Multiplication*****");
            System.out.println("*****4.Division*****");
            System.out.println("*****5.Exit*****");
            System.out.println("Enter the number of the arithematic operation you want to perform : ");
            option = sc.nextInt();
            if (1 <= option && option <= 4) {
                System.out.println("Enter the first number : ");
                double num1 = sc.nextDouble();
                System.out.println("Enter the second number : ");
                double num2 = sc.nextDouble();
                if (option == 1) {
                    System.out.println("Solution : " + addition(num1, num2));
                } else if (option == 2) {
                    System.out.println("Solution : " + subtraction(num1, num2));
                } else if (option == 3) {
                    System.out.println("Solution : " + multiplication(num1, num2));
                } else if (option == 4) {
                    if (num2 != 0) {
                        System.out.println("Solution : " + division(num1, num2));
                    } else {
                        System.out.println("The Denominator cannot be zero");
                    }
                }
            } 
            else if(option > 5 || option == 0){
                System.out.println("Select the correct option");
            }
        }
        printExitMessage();
    }
}