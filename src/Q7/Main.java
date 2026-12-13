<<<<<<< HEAD
package Q7;

public class Main {

	public static void main(String[] args) {
		Circle circle = new Circle ();
		Rectangle rectangle = new Rectangle ();
		
		System.out.println("Circle Area:" + circle.area());
		System.out.println("Rectangle Area:" + rectangle.area() );
		
	}

=======

package Q7;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double principal = input.nextDouble();

        System.out.print("Enter rate of interest: ");
        double rate = input.nextDouble();

        System.out.print("Enter time period in years: ");
        double time = input.nextDouble();

        double interest = (principal * rate * time) / 100;

        System.out.println("Simple Interest: " + interest);

        input.close();
    }
>>>>>>> fd53bf4670876fce6eb63ebbf2a98641a75778ac
}
