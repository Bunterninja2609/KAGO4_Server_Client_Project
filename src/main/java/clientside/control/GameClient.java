package clientside.control;

import clientside.network.ClientNetworkHandler;
import general.Config;
import general.network.NetworkCode;
import general.network.NetworkResponse;
import general.model.network.UserData;

public class GameClient extends ClientNetworkHandler {

    private volatile UserData self; // null wenn nicht angemeldet
    private volatile UserData[] users = new UserData[0];

    public GameClient(String pServerIP, int pServerPort) {
        super(pServerIP, pServerPort);
        System.out.println("Connecting to " + pServerIP + ":" + pServerPort);
        if (isConnected()) {
            // Connect Message
            connect(Config.USERNAME);
        } else {
            System.err.println("Could not connect to " + pServerIP + ":" + pServerPort);
        }
    }

    public void connect(String username) {
        send(NetworkCode.CLIENT_CONNECT, username);
    }

    @Override
    public void process(NetworkResponse response) {
        switch (response.code()) {
            case SERVER_CONNECTION_ACCEPTED -> {
                self = response.get(0);
                System.out.println("[CLIENT] Connected as '" + self.username() + "' (#" + self.id() + ")");
            }
            case SERVER_CONNECTION_DENIED -> {
                String reason = response.get(0);
                System.err.println("[CLIENT] Connection denied: " + reason);
                // TODO: im UI anzeigen
            }
            case SERVER_NEW_CONNECTION -> {
                users = response.get(0);
                System.out.println("[CLIENT] Users: " + describeUsers());
            }
            case SERVER_USER_DISCONNECTED -> {
                UserData left = response.get(0);
                users = response.get(1);
                System.out.println("[CLIENT] '" + left.username() + "' left. Users: " + describeUsers());
            }
            case SERVER_SUBGRID_SIZE -> {
                int count = response.<Integer>get(0);
                int width = response.<Integer>get(1);
                int height = response.<Integer>get(2);
                System.out.printf("[CLIENT] Game starts: %d subgrids of %dx%d%n", count, width, height);
                if (ProgramController.Instance != null) {
                    ProgramController.Instance.getPreGameManager().setSubgridSize(count, width, height);
                }
            }
            case SERVER_SHIPTYPES_AMOUNT -> {
                int destroyers = response.<Integer>get(0);
                int helipad = response.<Integer>get(1);
                int gunship = response.<Integer>get(2);
                int aircraft_carrier = response.<Integer>get(3);
                System.out.printf("[CLIENT] Game starts: %d destroyers, %d helipads, %d gunships, %d aircraft carrier", destroyers, helipad, gunship, aircraft_carrier);
                if (ProgramController.Instance != null) {
                    ProgramController.Instance.getPreGameManager().setShipTypesAmount(destroyers, helipad, gunship, aircraft_carrier);
                }
            }
            case SERVER_ATTACK -> ProgramController.Instance.getGameManager().bufferAttack(response.get(0), response.get(1), response.get(2));
            case SERVER_ANIMATE_ATTACK -> ProgramController.Instance.getBattleGridRepresentation().startPayloadAnimation(response.get(0), response.get(1), response.get(2), response.get(3), response.get(4), response.get(5));
            case SERVER_SET_TURN -> ProgramController.Instance.getGameManager().setPlayerAtTurn(response.get(0));
            case SERVER_START_GAME -> ProgramController.Instance.startGame(response.get(0));
            case SERVER_WON_GAME -> {
                System.out.println("[CLIENT] Game won! " + response.get(0));
                ProgramController.Instance.getGameManager().win();
            }
            case SERVER_LOST_GAME -> {
                System.out.println("[CLIENT] Lost game: " + response.get(0));
                ProgramController.Instance.getGameManager().lose();
            }
            default -> System.err.println("[CLIENT] Unhandled code " + response.code());
        }
    }

    public boolean isLoggedIn() {
        return self != null;
    }

    public UserData getSelf() {
        return self;
    }

    public UserData[] getUsers() {
        return users.clone();
    }

    private String describeUsers() {
        StringBuilder sb = new StringBuilder();
        for (UserData user : users) {
            if (!sb.isEmpty()) sb.append(", ");
            sb.append(user.username()).append(" (#").append(user.id()).append(')');
        }
        return sb.toString();
    }
}
