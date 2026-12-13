<<<<<<< HEAD
package Q10;

public class Main {

	public static void main(String[] args) {
		Duck d = new Duck ();
		 d.swim();
		 d.fly();

	}

=======

package Q10;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();

        System.out.print("Enter price per item: ");
        double price = input.nextDouble();

        double totalCost = quantity * price;

        System.out.println("Total Cost: " + totalCost);

        input.close();
    }
>>>>>>> fd53bf4670876fce6eb63ebbf2a98641a75778ac
}
