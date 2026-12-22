package Q12;

public class Rectangle {
	double width;
    double height;

    public Rectangle(double width, double height) {

        this.width = width;
        this.height = height;
    }

    @Override
    public String toString() {

        return "Rectangle Width: " + width
                + ", Height: " + height;

}
}
