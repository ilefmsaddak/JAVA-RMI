package tn.utm.rmi.part4.client;

import tn.utm.rmi.part4.interfaces.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

public class Part4Client {

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost");
            TaskManager manager = (TaskManager) registry.lookup("TaskManager");

            // Utilisation de l'implémentation séparée du Callback
            TaskCallback client = new TaskCallbackImpl();
            manager.subscribe(client);
            System.out.println("Abonné aux notifications du TaskManager.");

            // 1. Création d'une tâche (Passage par Valeur / TaskData)
            TaskData data = new TaskData("Analyse RMI", "Étude du passage par référence", 3);
            System.out.println("Création de la tâche : " + data.title);
            TaskHandle handle = manager.createTask(data);

            // 2. Monitoring et Mise à jour via le Handle (Passage par Référence / TaskHandle)
            System.out.println("Statut initial : " + handle.getStatus());
            
            System.out.println("Mise à jour de la progression à 50%...");
            handle.updateProgress(50);
            System.out.println("Nouveau statut : " + handle.getStatus());

            // Listage des tâches en attente
            List<String> pending = manager.listPendingTasks();
            System.out.println("Tâches en attente sur le serveur : " + pending);

            // 3. Complétion de la tâche
            System.out.println("Finalisation de la tâche...");
            handle.complete("Rapport généré avec succès.");
            
            System.out.println("Statut final : " + handle.getStatus());

            // Attendre un peu pour recevoir les derniers callbacks
            Thread.sleep(1000);
            System.out.println("\nFin du test client.");
            System.exit(0);

        } catch (Exception e) {
            System.err.println("Erreur client : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
