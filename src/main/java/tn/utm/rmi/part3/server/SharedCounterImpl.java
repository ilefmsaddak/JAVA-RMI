package tn.utm.rmi.part3.server;

import tn.utm.rmi.part3.interfaces.SharedCounter;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.concurrent.atomic.AtomicInteger;

public class SharedCounterImpl extends UnicastRemoteObject implements SharedCounter {
    private AtomicInteger value = new AtomicInteger(0);

    public SharedCounterImpl() throws RemoteException {
        super();
    }

    @Override
    public void increment() throws RemoteException {
        value.incrementAndGet();
    }

    @Override
    public void decrement() throws RemoteException {
        value.decrementAndGet();
    }

    @Override
    public int getValue() throws RemoteException {
        return value.get();
    }

    @Override
    public void reset() throws RemoteException {
        value.set(0);
    }
}
