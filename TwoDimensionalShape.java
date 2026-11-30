public abstract class TwoDimensionalShape extends Shape {

    public TwoDimensionalShape() {
        this.numberOfDimensions = 2;
    }

    @Override
    public double getVolume() {
        return 0;
    }
}
