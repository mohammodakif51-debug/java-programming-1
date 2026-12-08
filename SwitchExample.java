// public class Ifcondition {
//     public static void main(String[] args) {

//         int age = 30;

//         if (age >= 18) {
//             System.out.println("He is an adult");
//         }
//     }
// }
// import java.util.Scanner;
// public class Ifcondition {

//     public static void main(String[]args){
//         Scanner input=new Scanner(System.in);
//         System.out.println("Enter your number:");
//         int a=input.nextInt();
//         // System.out.println("The result is "+a);
//         if(a%2!=1){
//             System.out.println("Even");
//         }else{
//             System.out.println("ODD");
//         }

//     }
// } 

import java.util.Scanner;

public class SwitchExample {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double a = input.nextDouble();

        System.out.print("Enter second number: ");
        double b = input.nextDouble();

        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.print("Choose an option: ");
        int choice = input.nextInt();

        switch (choice) {

            case 1:
                System.out.println("Result: " + (a + b));
                break;

            case 2:
                System.out.println("Result: " + (a - b));
                break;

            case 3:
                System.out.println("Result: " + (a * b));
                break;

            case 4:
                if (b != 0) {
                    System.out.println("Result: " + (a / b));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            default:
                System.out.println("Invalid choice");
        }

        input.close();
    }
}