# Java Shape Viewer

A Java Swing desktop application for exploring two-dimensional and three-dimensional geometric shapes, calculating their area or volume, and displaying graphical representations.

## Features
- Select from nine shapes: circle, square, triangle, rectangle, sphere, cube, cone, cylinder, and torus.
- Dynamic dimension input fields based on the selected shape.
- Area or volume calculations and graphical shape previews.
- Numeric input error handling.

## Technologies and concepts
Java, Swing, AWT, Graphics2D, abstract classes, inheritance, polymorphism, encapsulation, method overriding, HashMap, and event listeners.

## Architecture
| Component | Responsibility |
| --- | --- |
| Shape | Abstract base class |
| TwoDimensionalShape | Base class for area calculations |
| ThreeDimensionalShape | Base class for volume calculations |
| Concrete shape classes | Shape-specific dimensions and calculations |
| ShapeFactory | Creates the selected shape object |
| ShapeGUI | User interface, input handling, and drawing |

## Build and run
Install JDK 21 and open a terminal in the repository directory. A graphical desktop is required.

```sh
mkdir out
javac -d out *.java
java -cp out ShapeGUI
```

## Using the application
Select a shape, enter its dimensions, and click Calculate to view the result and drawing. Enter positive, finite dimensions.

## Future improvements
- Validate that all dimensions are positive and finite.
- Add unit tests for geometry calculations.
- Improve drawing scaling for extreme dimensions.

## Verification
All source files compile with JDK 21. Interactive GUI behavior has not been verified in this packaging environment.
