package Q10;

public class Duck implements Swimable, Flyable{
	@Override
	public void swim() {
		System.out.println("Duck is Swimming.");
		
		
	}
	@Override
	public void fly() {
		System.out.println("Duck is flying.");
	}

	
}
