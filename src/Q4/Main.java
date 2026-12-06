package Q4;

public class Main {

	public static void main(String[] args) {
		
		
		
		double a = 8;
		double b = 6;
		double c = 7;
		
		double s = (a+b+c)/2;
		double area =Math.sqrt(s*(s-a)*(s-b)*(s-c));
		
		System.out.println("Semi perimeter:"+ s);
		System.out.println("Area of Triangle:"+ area);
		
		
				
	}

}
