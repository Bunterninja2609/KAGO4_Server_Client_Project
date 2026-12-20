package serverside.control;

import KAGO_framework.model.abitur.datenstrukturen.List;
import general.Config;
import general.model.Player;
import general.network.NetworkCode;
import general.network.NetworkResponse;
import general.model.network.UserData;
import serverside.network.ServerNetworkHandler;

public class GameServer extends ServerNetworkHandler {

    // nur angemeldete spieler
    // List ist nicht thread-sicher, deshalb immer mit synchronized (players) benutzen
    private final List<Player> players = new List<>();
    private int nextPlayerId = 0;

    public GameServer(int pPort) {
        super(pPort);
        System.out.println("Server started on port " + pPort);
    }

    @Override
    public void processNewConnection(String pClientIP, int pClientPort) {
        System.out.println("New connection from " + pClientIP + ":" + pClientPort);
    }

    @Override
    public void process(String pClientIP, int pClientPort, NetworkResponse response) {
        System.out.println("[Server] " + pClientIP + ":" + pClientPort + ": " + response.code());
        switch (response.code()) {
            case CLIENT_CONNECT -> handleConnect(pClientIP, pClientPort, response.get(0));
            case CLIENT_SEND_SUBGRIDS -> ServerController.Instance.getPreGameManager().receiveSubgrids(pClientIP, pClientPort, response.get(0));
            case CLIENT_TAKE_TURN -> ServerController.Instance.getGameManager().takeTurn(response.get(0), response.get(1), response.get(2), response.get(3), response.get(4), response.get(5));
            default -> System.err.println("[Server] Unhandled code " + response.code());
        }
    }

    @Override
    public void processClosingConnection(String pClientIP, int pClientPort) {
        System.out.println("Closing connection from " + pClientIP + ":" + pClientPort);
        Player removed = null;
        synchronized (players) {
            players.toFirst();
            while (players.hasAccess()) {
                Player player = players.getContent();
                if (isPlayer(player, pClientIP, pClientPort)) {
                    players.remove();
                    removed = player;
                    break;
                }
                players.next();
            }
        }
        if (removed != null) {
            sendToPlayers(NetworkCode.SERVER_USER_DISCONNECTED, UserData.of(removed), getUserData());
        }
    }

    public void startPreGame(int subgridCount, int width, int height, int destroyers, int helipdad, int gunship, int aircraft_carrier) {
        validateSubgridSize(subgridCount, width, height);
        sendToPlayers(NetworkCode.SERVER_SUBGRID_SIZE, subgridCount, width, height);
        sendToPlayers(NetworkCode.SERVER_SHIPTYPES_AMOUNT, destroyers, helipdad, gunship, aircraft_carrier);
    }

    public static void validateSubgridSize(int subgridCount, int width, int height) {
        if (subgridCount < 1 || subgridCount > Config.PLACEABLE_SHIPS) {
            throw new IllegalArgumentException("Anzahl Subgrids muss zwischen 1 und " + Config.PLACEABLE_SHIPS + " liegen");
        }
        if (width < 1 || height < 1) {
            throw new IllegalArgumentException("Width und Height müssen mindestens 1 sein");
        }
        int min = Config.MIN_SUBGRID_LENGTH_IF_ONE_WIDE;
        if ((width == 1 && height < min) || (height == 1 && width < min)) {
            throw new IllegalArgumentException("Ist eine Seite 1, muss die andere mindestens " + min + " sein");
        }
    }

    private void handleConnect(String pClientIP, int pClientPort, String username) {
        String name = username == null ? "" : username.trim();
        Player player = null;
        String error = null;
        boolean isNew = false;

        // nur pruefen und eintragen, gesendet wird erst danach (ausserhalb von synchronized)
        synchronized (players) {
            player = getPlayer(pClientIP, pClientPort);
            if (player == null) {
                if (name.isEmpty()) {
                    error = NetworkCode.DENIED_INVALID_USERNAME;
                } else if (isNameTaken(name)) {
                    error = NetworkCode.DENIED_USERNAME_TAKEN;
                } else {
                    player = new Player(nextPlayerId, username, pClientIP, pClientPort);
                    nextPlayerId++;
                    players.append(player);
                    isNew = true;
                }
            }
        }

        if (error != null) {
            send(pClientIP, pClientPort, NetworkCode.SERVER_CONNECTION_DENIED, error);
            return;
        }
        send(pClientIP, pClientPort, NetworkCode.SERVER_CONNECTION_ACCEPTED, UserData.of(player));
        if (isNew) {
            System.out.println("Player '" + player.getName() + "' joined as #" + player.getiD());
            sendToPlayers(NetworkCode.SERVER_NEW_CONNECTION, (Object) getUserData());
        }
    }

    private boolean isNameTaken(String name) {
        synchronized (players) {
            players.toFirst();
            while (players.hasAccess()) {
                if (players.getContent().getName().equalsIgnoreCase(name)) {
                    return true;
                }
                players.next();
            }
            return false;
        }
    }

    public void sendToPlayers(NetworkCode code, Object... values) {
        for (Player player : getPlayerArray()) {
            send(player.getIP(), player.getPort(), code, values);
        }
    }

    public Player getPlayer(String pClientIP, int pClientPort) {
        synchronized (players) {
            players.toFirst();
            while (players.hasAccess()) {
                Player player = players.getContent();
                if (isPlayer(player, pClientIP, pClientPort)) {
                    return player;
                }
                players.next();
            }
            return null;
        }
    }

    // gibt eine kopie zurueck, damit niemand von aussen die liste veraendert
    public List<Player> getPlayers() {
        List<Player> copy = new List<>();
        for (Player player : getPlayerArray()) {
            copy.append(player);
        }
        return copy;
    }

    public UserData[] getUserData() {
        Player[] array = getPlayerArray();
        UserData[] users = new UserData[array.length];
        for (int i = 0; i < array.length; i++) {
            users[i] = UserData.of(array[i]);
        }
        return users;
    }

    private Player[] getPlayerArray() {
        synchronized (players) {
            int count = 0;
            players.toFirst();
            while (players.hasAccess()) {
                count++;
                players.next();
            }

            Player[] array = new Player[count];
            int i = 0;
            players.toFirst();
            while (players.hasAccess()) {
                array[i] = players.getContent();
                i++;
                players.next();
            }
            return array;
        }
    }

    private boolean isPlayer(Player player, String pClientIP, int pClientPort) {
        return player.getPort() == pClientPort && pClientIP.equals(player.getIP());
    }
}
