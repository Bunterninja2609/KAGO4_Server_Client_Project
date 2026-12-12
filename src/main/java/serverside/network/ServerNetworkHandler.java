package serverside.network;

import KAGO_framework.model.abitur.netz.Server;
import general.network.NetworkCode;
import general.network.NetworkProtocol;
import general.network.NetworkResponse;

public abstract class ServerNetworkHandler extends Server {

    public ServerNetworkHandler(int pPort) {
        super(pPort);
    }

    public void send(String pClientIP, int pClientPort, NetworkCode code, Object... values) {
        checkAllowed(code);
        this.send(pClientIP, pClientPort, NetworkProtocol.encode(code, values));
    }

    public void sendToAll(NetworkCode code, Object... values) {
        checkAllowed(code);
        this.sendToAll(NetworkProtocol.encode(code, values));
    }

    public abstract void process(String pClientIP, int pClientPort, NetworkResponse response);

    @Override
    public void processMessage(String pClientIP, int pClientPort, String pMessage) {
        NetworkResponse response;
        try {
            response = NetworkProtocol.decode(pMessage);
        } catch (IllegalArgumentException e) {
            System.err.printf("[SERVER-NETWORK]: Received invalid message from %s:%d (%s):%n%s%n",
                    pClientIP, pClientPort, e.getMessage(), pMessage);
            return;
        }

        if (!response.code().isAllowedToServer()) {
            System.err.printf("[SERVER-NETWORK]: %s:%d sent server-only code %s%n",
                    pClientIP, pClientPort, response.code());
            return;
        }

        this.process(pClientIP, pClientPort, response);
    }

    private static void checkAllowed(NetworkCode code) {
        if (!code.isAllowedToClient()) {
            throw new IllegalArgumentException(code + " darf nicht vom Server gesendet werden");
        }
    }
}
