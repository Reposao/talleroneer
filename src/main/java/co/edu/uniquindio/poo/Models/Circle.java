package co.edu.uniquindio.poo.Models;
import co.edu.uniquindio.poo.Interfaces.Shape;

public class Circle implements Shape {
    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() { return radius; }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}
