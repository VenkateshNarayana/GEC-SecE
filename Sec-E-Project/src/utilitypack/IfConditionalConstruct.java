/*
Author :
Date    : 19-01-26
Conditonal Constructs
1. if
2. if /else
3. if /else if/ else
4. nested if
5. switch case
6. ternary operator
*/
public class IfConditionalConstruct {
    public static void main(String[] args) {
        short firstNumber = 98, secondNumber = 100;
        // solution if using if
        if (firstNumber > secondNumber) {
            System.out.println("Greater is first number:" + firstNumber);
        } else {
            System.out.println(("Greater is second number:" + secondNumber));
        }
        // solution 2 - use ternary operator(?:)
        System.out.println("Sum of 2 numbers is " + (firstNumber + secondNumber));
        short maxOf2Numbers = (firstNumber > secondNumber) ? firstNumber : secondNumber;
        System.out.println("Greater of " + firstNumber + " and " + secondNumber + " is " + maxOf2Numbers);
        System.out.printf("Greater of %d and %d is %d", firstNumber, secondNumber, maxOf2Numbers);
    }

}
