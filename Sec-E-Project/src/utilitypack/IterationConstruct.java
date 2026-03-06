
/*
Author:
Date  : 27-01-26
Looping constructs
1. for loop : when we know the no of iterations
2. while loop : when we dont know the no of iterations
3. do while : when we want to execute our statements
 atleast once before for condition

*/
import java.util.Scanner;

public class IterationConstruct {
    public static void main(String[] args) {

        Scanner scObject = new Scanner(System.in);
        // using do while
        // show a menu and ask for options
        byte option;
        do {
            System.out.println("PROGRAM MENU");
            System.out.println("Option 1: Print Multiplicaion Table");
            System.out.println("Option 2: Find factorial");
            System.out.println("Option 3: Printing digits of a number");
            System.out.println("Option 4: Exit");
            System.out.print("Enter the option:");
            option = scObject.nextByte();
            switch (option) {
                case 1: {
                    // 1. for loop example
                    // Printing of multiplication table
                    int multiplier;
                    System.out.print("Enter the multiplier:");
                    multiplier = scObject.nextInt();
                    for (int i = 1; i <= 10; i++) {
                        System.out.println(multiplier + "x" + i + " = " + i * multiplier);
                    }
                    break;
                }
                case 2: {
                    // 1. for loop example
                    // Print factorial
                    int factorial = 1, number;
                    System.out.print("Enter the number:");
                    number = scObject.nextInt();
                    for (int i = 1; i <= number; i++) {
                        factorial *= i;
                    }
                    System.out.println("Factorial of " + number + " = " + factorial);
                    break;
                }
                case 3: {
                    // using while loop
                    // Extracting digits from a given number
                    int number;
                    System.out.print("Enter a number:");
                    number = scObject.nextInt();
                    while (number > 0) {
                        int digit = number % 10;
                        System.out.println("Digit=" + digit);
                        number /= 10;
                    }
                    // System.out.println("number after while loop " + number);
                    break;
                }
                case 4:
                    System.out.println("Thanks for using my application...");
                    break;
                default:
                    System.out.println("Invalid input...please enter option between [1-3]");
            }
        } while (option != 4); // 4 is for exit
        scObject.close();

    }

}
