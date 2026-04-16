package tn.utm.rmi.part1.server;

import tn.utm.rmi.part1.interfaces.Shape;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CircleImpl extends UnicastRemoteObject implements Shape {
    private double radius;

    public CircleImpl(double radius) throws RemoteException {
        super();
        this.radius = radius;
    }

    @Override
    public double area() throws RemoteException {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() throws RemoteException {
        return 2 * Math.PI * radius;
    }

    @Override
    public String describe() throws RemoteException {
        return "Circle with radius " + radius;
    }
}
