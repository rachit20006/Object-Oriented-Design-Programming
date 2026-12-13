package Q6;

<<<<<<< HEAD
public class Main {

	public static void main(String[] args) {
		Car c = new Car ();
		
		c.start();
=======
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner input= new Scanner (System.in);
		
		System.out.println("Enter temperature in Celsius");
		
		double celsius = input.nextDouble();
	    double fehrenheit =celsius *9 /5 +32;
		
		System.out.println("Temperature in Fahrenheit:"+ fehrenheit);
>>>>>>> fd53bf4670876fce6eb63ebbf2a98641a75778ac
		

	}

}
