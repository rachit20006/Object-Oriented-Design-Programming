<<<<<<< HEAD
package Q8;

public class Main {

	public static void main(String[] args) {
		WashingMachine W = new WashingMachine ();
		
		W.turnOn();
		W.operate();

	}

=======

package Q8
;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = input.nextInt();

        System.out.print("Enter second number: ");
        int num2 = input.nextInt();

        System.out.println("Addition: " + (num1 + num2));
        System.out.println("Subtraction: " + (num1 - num2));
        System.out.println("Multiplication: " + (num1 * num2));

        if (num2 != 0) {
            System.out.println("Division: " + ((double) num1 / num2));
        } else {
            System.out.println("Division: Cannot divide by zero");
        }

        input.close();
    }
>>>>>>> fd53bf4670876fce6eb63ebbf2a98641a75778ac
}
