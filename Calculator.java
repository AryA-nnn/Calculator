import java.util.Scanner;

public class Calculator {
    public static double Add( double num1, double num2){
        return num1 + num2;
    }
    public static double Sub(double num1, double num2){
        return num1 - num2;
    }
    public static double Mul(double num1, double num2){
        return num1 * num2;
    }
    public static double  Div(double num1, double num2){
        return num1 / num2;
    }
    public static void Exit(){
        System.out.println("Thank You For Playing");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("*****Calculator*****");
        System.out.println("*****1.Addition*****");
        System.out.println("*****2.Substraction*****");
        System.out.println("*****3.Multipication*****");
        System.out.println("*****4.Division*****");
        System.out.println("*****5.Exit*****");
        System.out.println("Enter the number of the arithematic operation you want to perform : ");
        int option = sc.nextInt();
        System.out.println("Enter the first number : ");
        double num1 = sc.nextDouble();
        System.out.println("Enter the second number : ");  
        double num2 = sc.nextDouble();
        
        if(option == 1){
            System.out.println("Solution : " + Add(num1,num2));
        }
        else if ( option == 2 ){
             System.out.println("Solution : " + Sub(num1,num2));
        }
        else if (option==3){
             System.out.println("Solution : " + Mul(num1,num2));
        }
        else if(option==4){
            if (num2!=0){
                System.out.println("Solution : " + Div(num1,num2));
            }
            else{
                System.out.println("The Denominator cannot be zero");
            }    
        }
        else if(option==5){
            Exit();
        }
        else{
            System.out.println("Select the correct option");
        }
    }
}