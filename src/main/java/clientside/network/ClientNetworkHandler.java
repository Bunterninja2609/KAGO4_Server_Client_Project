package clientside.network;

import KAGO_framework.model.abitur.netz.Client;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import general.network.NetworkCode;
import general.network.NetworkResponse;

public abstract class ClientNetworkHandler extends Client {

    private final Gson gson;

    public ClientNetworkHandler(String pServerIP, int pServerPort) {
        super(pServerIP, pServerPort);
        this.gson = new Gson();
    }

    public <T> void send(NetworkCode code, T... obj) {
        JsonObject object = new JsonObject();
        object.addProperty("code", code.getCode());
        object.addProperty("size", obj.length);

        JsonObject valueObject = new JsonObject();
        for (T data : obj) {
            valueObject.addProperty(data.getClass().getName(), this.gson.toJson(obj));
        }

        object.add("value", valueObject);
        String str = gson.toJson(object);
        this.send(str);
    }

    public abstract <T> void process(NetworkResponse<T> response);

    @Override
    public void processMessage(String pMessage) {
        JsonObject object = JsonParser.parseString(pMessage).getAsJsonObject();
        NetworkCode code = NetworkCode.getByCode(object.getAsJsonObject("code").getAsInt());
        
        if (code == null) {
            System.err.println(String.format("[CLIENT-NETWORK]: Received invalid server message:\n%s", pMessage));
            return;
        }
        
        Object[] values = new Object[object.getAsJsonObject("size").getAsInt()];
        // TODO: fetch values

        //this.process();
    }
}
