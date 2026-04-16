package tn.utm.rmi.part1.client;

import tn.utm.rmi.part1.interfaces.Shape;
import tn.utm.rmi.part1.interfaces.ShapeFactory;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class MainClient {
    public static void main(String[] args) {
        String host = (args.length < 1) ? "localhost" : args[0];
        try {
            Registry registry = LocateRegistry.getRegistry(host);
            ShapeFactory factory = (ShapeFactory) registry.lookup("ShapeFactory");

            System.out.println("Available types: " + String.join(", ", factory.availableTypes()));

            Shape circle = factory.createShape("circle", 5.0);
            Shape rect = factory.createShape("rectangle", 4.0, 6.0);
            Shape triangle = factory.createShape("triangle", 3.0, 4.0, 5.0);

            printShape(circle);
            printShape(rect);
            printShape(triangle);

        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }

    private static void printShape(Shape s) throws Exception {
        System.out.println("--- " + s.describe() + " ---");
        System.out.println("Area: " + s.area());
        System.out.println("Perimeter: " + s.perimeter());
    }
}
