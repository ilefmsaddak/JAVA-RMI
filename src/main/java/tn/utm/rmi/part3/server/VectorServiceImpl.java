package tn.utm.rmi.part3.server;

import tn.utm.rmi.part3.interfaces.Vector2D;
import tn.utm.rmi.part3.interfaces.VectorService;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class VectorServiceImpl extends UnicastRemoteObject implements VectorService {
    public VectorServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public double magnitude(Vector2D v) throws RemoteException {
        // Demonstrate that modifying v here doesn't affect client
        v.x = 999; 
        return Math.sqrt(v.x * v.x + v.y * v.y);
    }

    @Override
    public Vector2D normalize(Vector2D v) throws RemoteException {
        double m = Math.sqrt(v.x * v.x + v.y * v.y);
        return new Vector2D(v.x / m, v.y / m);
    }

    @Override
    public Vector2D add(Vector2D a, Vector2D b) throws RemoteException {
        return new Vector2D(a.x + b.x, a.y + b.y);
    }
}
