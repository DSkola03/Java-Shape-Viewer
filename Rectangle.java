public class Rectangle extends TwoDimensionalShape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public String describe() {
        return "Rectangle with length " + length + " and width " + width;
    }

    @Override
    public double getArea() {
        return length * width;
    }
}
