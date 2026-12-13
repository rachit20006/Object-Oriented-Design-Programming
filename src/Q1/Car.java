package Q1;

public class Car extends Vehicle {
	@Override
	void start() {

        super.start();

        System.out.println("Child Class");
    }
}
