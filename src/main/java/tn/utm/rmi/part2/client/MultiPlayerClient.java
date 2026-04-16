package tn.utm.rmi.part2.client;

import tn.utm.rmi.part2.interfaces.GameServer;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class MultiPlayerClient {
    public static void main(String[] args) {
        String[] names = {"Alice", "Bob", "Charlie"};
        for (String name : names) {
            new Thread(() -> {
                try {
                    Registry registry = LocateRegistry.getRegistry("localhost");
                    GameServer server = (GameServer) registry.lookup("GameServer");
                    
                    GameCallbackImpl cb = new GameCallbackImpl();
                    String id = server.joinGame(name, cb);
                    
                    server.sendAction(id, "Starts moving");
                    Thread.sleep(1000);
                    server.sendAction(id, "Attacks");
                    
                    Thread.sleep(2000);
                    server.leaveGame(id);
                    System.out.println(name + " finished session.");
                    
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }
}
