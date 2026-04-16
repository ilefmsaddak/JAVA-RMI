package tn.utm.rmi.part3.client;

import tn.utm.rmi.part3.interfaces.Vector2D;
import tn.utm.rmi.part3.interfaces.VectorService;
import tn.utm.rmi.part3.interfaces.SharedCounter;
import tn.utm.rmi.part3.interfaces.CounterService;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Part3Client {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost");

            // --- TEST PASSAGE PAR COPIE (Serializable) ---
            System.out.println("=== Test Passage par Copie (Vector2D) ===");
            VectorService vectorService = (VectorService) registry.lookup("VectorService");
            Vector2D v = new Vector2D(3.0, 4.0);
            
            System.out.println("Avant appel: " + v);
            double magnitude = vectorService.magnitude(v); // Le serveur modifie v.x à 999
            System.out.println("Magnitude reçue du serveur: " + magnitude);
            System.out.println("Après appel (Client): " + v);
            System.out.println("Observation: L'objet v n'a pas changé côté client (Passage par copie).\n");

            // --- TEST PASSAGE PAR REFERENCE (Remote) ---
            System.out.println("=== Test Passage par Référence (SharedCounter) ===");
            CounterService counterService = (CounterService) registry.lookup("CounterService");
            
            SharedCounter c1 = counterService.createCounter("Counter1");
            SharedCounter c2 = counterService.createCounter("Counter2");
            
            System.out.println("Initialisation: c1=" + c1.getValue() + ", c2=" + c2.getValue());
            
            counterService.atomicIncrement(c1, 5); // Le serveur incrémente via le stub
            c2.increment(); // Le client incrémente via son stub
            
            System.out.println("Après incréments: c1=" + c1.getValue() + ", c2=" + c2.getValue());
            System.out.println("Somme calculée par le serveur: " + counterService.sum(c1, c2));
            System.out.println("Observation: Les modifications sont visibles en temps réel (Passage par référence).");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
