package tn.utm.rmi.part1.server;

import tn.utm.rmi.part1.interfaces.Shape;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class TriangleImpl extends UnicastRemoteObject implements Shape {
    private double a, b, c;

    public TriangleImpl(double a, double b, double c) throws RemoteException {
        super();
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() throws RemoteException {
        double s = (a + b + c) / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    public double perimeter() throws RemoteException {
        return a + b + c;
    }

    @Override
    public String describe() throws RemoteException {
        return "Triangle (" + a + ", " + b + ", " + c + ")";
    }
}
