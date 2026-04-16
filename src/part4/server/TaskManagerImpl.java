package tn.utm.rmi.part4.server;

import tn.utm.rmi.part4.interfaces.TaskCallback;
import tn.utm.rmi.part4.interfaces.TaskData;
import tn.utm.rmi.part4.interfaces.TaskHandle;
import tn.utm.rmi.part4.interfaces.TaskManager;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class TaskManagerImpl extends UnicastRemoteObject implements TaskManager {
    private List<String> pendingTasks = new ArrayList<>();
    private List<TaskCallback> subscribers = new CopyOnWriteArrayList<>();

    public TaskManagerImpl() throws RemoteException {
        super();
    }

    @Override
    public TaskHandle createTask(TaskData data) throws RemoteException {
        pendingTasks.add(data.title);
        TaskHandle handle = new TaskHandleImpl(data.title, this);
        
        for (TaskCallback cb : subscribers) {
            try {
                cb.onTaskCreated(data);
            } catch (RemoteException e) {
                subscribers.remove(cb);
            }
        }
        return handle;
    }

    @Override
    public void subscribe(TaskCallback cb) throws RemoteException {
        subscribers.add(cb);
    }

    @Override
    public List<String> listPendingTasks() throws RemoteException {
        return new ArrayList<>(pendingTasks);
    }

    public void notifyCompletion(String title, String result) {
        pendingTasks.remove(title);
        for (TaskCallback cb : subscribers) {
            try {
                cb.onTaskCompleted(title, result);
            } catch (RemoteException e) {
                subscribers.remove(cb);
            }
        }
    }
}
