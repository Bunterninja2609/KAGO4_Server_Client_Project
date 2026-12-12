package general.network;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

// Format: {"code":1,"values":[...]}
public final class NetworkProtocol {

    private static final Gson GSON = new Gson();

    private NetworkProtocol() { }

    public static String encode(NetworkCode code, Object... values) {
        if (code == null) {
            throw new IllegalArgumentException("NetworkCode darf nicht null sein");
        }
        Class<?>[] types = code.getParameterTypes();
        if (values.length != types.length) {
            throw new IllegalArgumentException(String.format(
                    "%s erwartet %d Parameter, bekommen: %d", code, types.length, values.length));
        }

        JsonArray array = new JsonArray();
        for (int i = 0; i < values.length; i++) {
            if (values[i] != null && !types[i].isInstance(values[i])) {
                throw new IllegalArgumentException(String.format(
                        "%s Parameter %d muss vom Typ %s sein, ist aber %s",
                        code, i, types[i].getSimpleName(), values[i].getClass().getSimpleName()));
            }
            array.add(GSON.toJsonTree(values[i], types[i]));
        }

        JsonObject object = new JsonObject();
        object.addProperty("code", code.getCode());
        object.add("values", array);
        return GSON.toJson(object);
    }

    public static NetworkResponse decode(String message) {
        try {
            JsonObject object = JsonParser.parseString(message).getAsJsonObject();
            NetworkCode code = NetworkCode.getByCode(object.get("code").getAsInt());
            if (code == null) {
                throw new IllegalArgumentException("Unbekannter Code");
            }

            Class<?>[] types = code.getParameterTypes();
            JsonArray array = object.getAsJsonArray("values");
            if (array == null || array.size() != types.length) {
                throw new IllegalArgumentException(String.format(
                        "%s erwartet %d Parameter", code, types.length));
            }

            Object[] values = new Object[types.length];
            for (int i = 0; i < types.length; i++) {
                JsonElement element = array.get(i);
                values[i] = element.isJsonNull() ? null : GSON.fromJson(element, types[i]);
            }
            return new NetworkResponse(code, values);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (RuntimeException e) {
            throw new IllegalArgumentException("Ungültige Nachricht: " + e.getMessage(), e);
        }
    }
}
