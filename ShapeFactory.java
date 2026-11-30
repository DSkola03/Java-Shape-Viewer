public class ShapeFactory {

    public static Shape createShape(String shapeType, double... params) {
        switch (shapeType.toLowerCase()) {
            case "circle":
                return new Circle(params[0]);
            case "square":
                return new Square(params[0]);
            case "triangle":
                return new Triangle(params[0], params[1]);
            case "rectangle":
                return new Rectangle(params[0], params[1]);
            case "sphere":
                return new Sphere(params[0]);
            case "cube":
                return new Cube(params[0]);
            case "cone":
                return new Cone(params[0], params[1]);
            case "cylinder":
                return new Cylinder(params[0], params[1]);
            case "torus":
                return new Torus(params[0], params[1]);
            default:
                return null;
        }
    }
}
