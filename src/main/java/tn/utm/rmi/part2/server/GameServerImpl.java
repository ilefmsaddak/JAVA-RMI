package tn.utm.rmi.part2.server;

import tn.utm.rmi.part2.interfaces.GameCallback;
import tn.utm.rmi.part2.interfaces.GameServer;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class GameServerImpl extends UnicastRemoteObject implements GameServer {
    private Map<String, GameCallback> players = new ConcurrentHashMap<>();

    public GameServerImpl() throws RemoteException {
        super();
    }

    @Override
    public String joinGame(String playerName, GameCallback cb) throws RemoteException {
        String playerId = UUID.randomUUID().toString();
        
        // Notify others
        broadcast(p -> p.onPlayerJoined(playerName));
        
        players.put(playerId, cb);
        System.out.println("Player " + playerName + " joined with ID " + playerId);
        return playerId;
    }

    @Override
    public void sendAction(String playerId, String action) throws RemoteException {
        System.out.println("Action from " + playerId + ": " + action);
        broadcast(p -> p.onGameEvent("Player " + playerId + " performed: " + action));
    }

    @Override
    public void leaveGame(String playerId) throws RemoteException {
        players.remove(playerId);
        System.out.println("Player " + playerId + " left.");
    }

    @Override
    public int getPlayerCount() throws RemoteException {
        return players.size();
    }

    private interface CallbackTask {
        void attempt(GameCallback cb) throws RemoteException;
    }

    private void broadcast(CallbackTask task) {
        players.forEach((id, cb) -> {
            try {
                task.attempt(cb);
            } catch (RemoteException e) {
                System.out.println("Removing unresponsive player: " + id);
                players.remove(id);
            }
        });
    }
}
