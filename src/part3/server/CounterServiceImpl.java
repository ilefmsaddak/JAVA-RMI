package tn.utm.rmi.part3.server;

import tn.utm.rmi.part3.interfaces.CounterService;
import tn.utm.rmi.part3.interfaces.SharedCounter;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CounterServiceImpl extends UnicastRemoteObject implements CounterService {
    public CounterServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public SharedCounter createCounter(String name) throws RemoteException {
        return new SharedCounterImpl();
    }

    @Override
    public void atomicIncrement(SharedCounter c, int n) throws RemoteException {
        for (int i = 0; i < n; i++) {
            c.increment();
        }
    }

    @Override
    public int sum(SharedCounter c1, SharedCounter c2) throws RemoteException {
        return c1.getValue() + c2.getValue();
    }
}
