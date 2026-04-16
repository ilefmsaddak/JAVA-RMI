package tn.utm.rmi.part4.client;

import tn.utm.rmi.part4.interfaces.TaskCallback;
import tn.utm.rmi.part4.interfaces.TaskData;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class TaskCallbackImpl extends UnicastRemoteObject implements TaskCallback {

    public TaskCallbackImpl() throws RemoteException {
        super();
    }

    @Override
    public void onTaskCreated(TaskData data) throws RemoteException {
        System.out.println("\n[CALLBACK] Nouvelle tâche créée : " + data.title + " (Priorité: " + data.priority + ")");
    }

    @Override
    public void onTaskCompleted(String taskTitle, String result) throws RemoteException {
        System.out.println("\n[CALLBACK] Tâche terminée : " + taskTitle + " | Résultat : " + result);
    }
}
