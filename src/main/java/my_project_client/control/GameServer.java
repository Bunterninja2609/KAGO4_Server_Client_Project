package my_project_client.control;

import KAGO_framework.model.abitur.netz.Server;

public class GameServer extends Server {
    public GameServer(int pPort) {
        super(pPort);
    }

    @Override
    public void processNewConnection(String pClientIP, int pClientPort) {
        System.out.println("New connection from " + pClientIP + ":" + pClientPort);
    }

    @Override
    public void processMessage(String pClientIP, int pClientPort, String pMessage) {
        System.out.println("[Server] " + pClientIP + ":" + pClientPort + ": " + pMessage);
    }

    @Override
    public void processClosingConnection(String pClientIP, int pClientPort) {
        System.out.println("Closing connection from " + pClientIP + ":" + pClientPort);
    }
}
