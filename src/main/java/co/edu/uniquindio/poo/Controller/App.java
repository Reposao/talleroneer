package co.edu.uniquindio.poo.Controller;

import co.edu.uniquindio.poo.Interfaces.Shape;
import co.edu.uniquindio.poo.Models.AreaCalculator;
import co.edu.uniquindio.poo.Models.Circle;
import co.edu.uniquindio.poo.Models.Rectangle;
import co.edu.uniquindio.poo.Models.Triangle;

// App.java
public class App {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Rectangle(4, 5),  
            new Circle(3),        
            new Triangle(6, 4)    
        };

        AreaCalculator calculator = new AreaCalculator();
        System.out.println("Área total: " + calculator.sum(shapes));
    }
}
