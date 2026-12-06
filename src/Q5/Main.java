package Q5;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter athe lengthnod Square:");
		double side =input.nextDouble();
		
		double area = side* side;
        
	     System.out.println("Area of Square:"+ area);
	     
		input.close();
		
		
	}

}
