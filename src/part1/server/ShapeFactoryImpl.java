package tn.utm.rmi.part1.server;

import tn.utm.rmi.part1.interfaces.Shape;
import tn.utm.rmi.part1.interfaces.ShapeFactory;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class ShapeFactoryImpl extends UnicastRemoteObject implements ShapeFactory {
    
    public ShapeFactoryImpl() throws RemoteException {
        super();
    }

    @Override
    public Shape createShape(String type, double... params) throws RemoteException {
        switch (type.toLowerCase()) {
            case "circle":
                if (params.length < 1) throw new RemoteException("Circle needs radius");
                return new CircleImpl(params[0]);
            case "rectangle":
                if (params.length < 2) throw new RemoteException("Rectangle needs width and height");
                return new RectangleImpl(params[0], params[1]);
            case "triangle":
                if (params.length < 3) throw new RemoteException("Triangle needs three sides");
                return new TriangleImpl(params[0], params[1], params[2]);
            default:
                throw new RemoteException("Unknown shape type: " + type);
        }
    }

    @Override
    public String[] availableTypes() throws RemoteException {
        return new String[] {"circle", "rectangle", "triangle"};
    }
}
