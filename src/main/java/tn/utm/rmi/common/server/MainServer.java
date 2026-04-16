package tn.utm.rmi.common.server;

import tn.utm.rmi.part1.interfaces.ShapeFactory;
import tn.utm.rmi.part1.server.ShapeFactoryImpl;
import tn.utm.rmi.part2.server.GameServerImpl;
import tn.utm.rmi.part3.server.VectorServiceImpl;
import tn.utm.rmi.part3.server.CounterServiceImpl;
import tn.utm.rmi.part4.server.TaskManagerImpl;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class MainServer {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.createRegistry(1099);
            
            ShapeFactory factory = new ShapeFactoryImpl();
            registry.rebind("ShapeFactory", factory);
            
            registry.rebind("GameServer", new GameServerImpl());
            registry.rebind("VectorService", new VectorServiceImpl());
            registry.rebind("CounterService", new CounterServiceImpl());
            registry.rebind("TaskManager", new TaskManagerImpl());
            
            System.out.println("All RMI Services are running...");
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
