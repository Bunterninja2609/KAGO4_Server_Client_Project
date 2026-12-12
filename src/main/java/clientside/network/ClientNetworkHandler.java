package clientside.network;

import KAGO_framework.model.abitur.netz.Client;
import general.network.NetworkCode;
import general.network.NetworkProtocol;
import general.network.NetworkResponse;

public abstract class ClientNetworkHandler extends Client {

    public ClientNetworkHandler(String pServerIP, int pServerPort) {
        super(pServerIP, pServerPort);
    }

    // wenn nur ein array uebergeben wird: (Object) array, sonst wird es aufgeteilt
    public void send(NetworkCode code, Object... values) {
        if (!code.isAllowedToServer()) {
            throw new IllegalArgumentException(code + " darf nicht vom Client gesendet werden");
        }
        this.send(NetworkProtocol.encode(code, values));
    }

    public abstract void process(NetworkResponse response);

    @Override
    public void processMessage(String pMessage) {
        NetworkResponse response;
        try {
            response = NetworkProtocol.decode(pMessage);
        } catch (IllegalArgumentException e) {
            System.err.printf("[CLIENT-NETWORK]: Received invalid server message (%s):%n%s%n", e.getMessage(), pMessage);
            return;
        }

        if (!response.code().isAllowedToClient()) {
            System.err.printf("[CLIENT-NETWORK]: Server sent client-only code %s%n", response.code());
            return;
        }

        this.process(response);
    }
}
