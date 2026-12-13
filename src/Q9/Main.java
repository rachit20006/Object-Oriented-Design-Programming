<<<<<<< HEAD
package Q9;

public class Main {

	public static void main(String[] args) {
		Car c = new Car();
		
		c.run();
		

	}

=======

package Q9;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = input.nextDouble();

        double area = Math.PI * radius * radius;

        System.out.println("Area of Circle: " + area);

        input.close();
    }
>>>>>>> fd53bf4670876fce6eb63ebbf2a98641a75778ac
}
