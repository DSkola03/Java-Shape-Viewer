public class Torus extends ThreeDimensionalShape {
    private double majorRadius;
    private double minorRadius;

    public Torus(double majorRadius, double minorRadius) {
        this.majorRadius = majorRadius;
        this.minorRadius = minorRadius;
    }

    @Override
    public String describe() {
        return "Torus with major radius " + majorRadius + " and minor radius " + minorRadius;
    }

    @Override
    public double getVolume() {
        return 2 * Math.PI * Math.PI * majorRadius * minorRadius * minorRadius;
    }
}
