package tn.utm.rmi.part4.server;

import tn.utm.rmi.part4.interfaces.TaskHandle;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class TaskHandleImpl extends UnicastRemoteObject implements TaskHandle {
    private String status = "PENDING";
    private int progress = 0;
    private String title;
    private TaskManagerImpl manager;

    public TaskHandleImpl(String title, TaskManagerImpl manager) throws RemoteException {
        super();
        this.title = title;
        this.manager = manager;
    }

    @Override
    public synchronized void updateProgress(int percent) throws RemoteException {
        this.progress = percent;
        this.status = "IN_PROGRESS";
        System.out.println("Task '" + title + "' progress: " + percent + "%");
    }

    @Override
    public synchronized void complete(String result) throws RemoteException {
        this.status = "DONE";
        System.out.println("Task '" + title + "' completed: " + result);
        manager.notifyCompletion(title, result);
    }

    @Override
    public synchronized String getStatus() throws RemoteException {
        return status + " (" + progress + "%)";
    }
}
