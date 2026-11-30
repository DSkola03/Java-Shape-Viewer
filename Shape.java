public abstract class Shape {
    protected int numberOfDimensions;

    public int getNumberOfDimensions() {
        return numberOfDimensions;
    }

    public abstract String describe();

    public abstract double getArea();

    public abstract double getVolume();
}
