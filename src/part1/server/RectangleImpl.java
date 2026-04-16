package tn.utm.rmi.part1.server;

import tn.utm.rmi.part1.interfaces.Shape;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class RectangleImpl extends UnicastRemoteObject implements Shape {
    private double width;
    private double height;

    public RectangleImpl(double width, double height) throws RemoteException {
        super();
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() throws RemoteException {
        return width * height;
    }

    @Override
    public double perimeter() throws RemoteException {
        return 2 * (width + height);
    }

    @Override
    public String describe() throws RemoteException {
        return "Rectangle [" + width + "x" + height + "]";
    }
}
