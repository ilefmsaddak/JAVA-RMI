package tn.utm.rmi.part2.client;

import tn.utm.rmi.part2.interfaces.GameCallback;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class GameCallbackImpl extends UnicastRemoteObject implements GameCallback {
    
    public GameCallbackImpl() throws RemoteException {
        super();
    }

    @Override
    public void onPlayerJoined(String playerName) throws RemoteException {
        log("NOTIF: Player joined: " + playerName);
    }

    @Override
    public void onGameEvent(String eventMessage) throws RemoteException {
        log("NOTIF: Event: " + eventMessage);
    }

    @Override
    public void onGameOver(String winner) throws RemoteException {
        log("NOTIF: Game Over! Winner: " + winner);
    }

    private void log(String msg) {
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.println("[" + time + "] " + msg);
    }
}
