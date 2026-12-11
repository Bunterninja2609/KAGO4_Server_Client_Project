package clientside.control;

import clientside.network.ClientNetworkHandler;
import general.network.NetworkResponse;

public class GameClient extends ClientNetworkHandler {
    public GameClient(String pServerIP, int pServerPort) {
        super(pServerIP, pServerPort);
        System.out.println("Connecting to " + pServerIP + ":" + pServerPort);
    }

    @Override
    public <T> void process(NetworkResponse<T> response) {
        switch (response.code()) {
            case CLIENT_CONNECT -> {

                break;
            }
        }
    }
}
