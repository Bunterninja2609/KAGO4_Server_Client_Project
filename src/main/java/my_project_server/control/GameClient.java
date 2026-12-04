package my_project_server.control;

import KAGO_framework.model.abitur.netz.Client;

public class GameClient extends Client {
    public GameClient(String pServerIP, int pServerPort) {

        super(pServerIP, pServerPort);
        System.out.println("Connecting to " + pServerIP + ":" + pServerPort);
    }

    @Override
    public void processMessage(String pMessage) {
        System.out.println("Client received: " + pMessage);
    }
}
