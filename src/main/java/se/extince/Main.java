package se.extince;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        /* Exercise 15 – Reverse a Number
Question
Ask the user for a positive integer. Reverse its digits using only arithmetic — no converting to a String. Print the reversed number.

Example interaction:

Enter a number: 12345
Reversed: 54321
Also test with 1000 — the result should be 1, not 0001.

Think about it: Use a while loop. Each iteration: extract the last digit with % 10, attach it to your result by multiplying the result by 10 and adding that digit, then strip the last digit with / 10. Stop when the number reaches 0.
*/

        int number=0;
        int reversed=0;

        Scanner scanner = new Scanner(System.in);
        IO.print("Enter a number: ");
        number = scanner.nextInt();
        while(number  > 0)
        {
            int digit = number % 10;
            reversed=reversed*10+digit;
            number=number/10;
        }
        IO.print("Reversed:" +reversed);


    }
}
