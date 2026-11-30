public class Triangle extends TwoDimensionalShape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public String describe() {
        return "Triangle with base " + base + " and height " + height;
    }

    @Override
    public double getArea() {
        return 0.5 * base * height;
    }
}
