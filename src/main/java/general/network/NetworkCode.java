package general.network;

import general.model.network.UserData;

// Typen der Parameter immer als Klasse angeben, also Integer.class statt int.class
public enum NetworkCode {

    // Verbindungsaufbau
    // parameter: username
    CLIENT_CONNECT(0x1, NetworkCodeType.CLIENT_TO_SERVER, String.class),

    // +OK, parameter: user mit id
    SERVER_CONNECTION_ACCEPTED(0x2, NetworkCodeType.SERVER_TO_CLIENT, UserData.class),

    // -ERR, parameter: fehlermeldung
    SERVER_CONNECTION_DENIED(0x3, NetworkCodeType.SERVER_TO_CLIENT, String.class),

    // parameter: alle user
    SERVER_NEW_CONNECTION(0x4, NetworkCodeType.SERVER_TO_CLIENT, UserData[].class),

    // parameter: user der gegangen ist, restliche user
    SERVER_USER_DISCONNECTED(0x5, NetworkCodeType.SERVER_TO_CLIENT, UserData.class, UserData[].class),

    // Spielstart
    // parameter: anzahl subgrids, width, height
    SERVER_SUBGRID_SIZE(0x10, NetworkCodeType.SERVER_TO_CLIENT, Integer.class, Integer.class, Integer.class);

    public static final String DENIED_INVALID_USERNAME = "Eindeutigen Username eingeben";
    public static final String DENIED_USERNAME_TAKEN = "Anderen Username wählen";

    private final int code;
    private final NetworkCodeType type;
    private final Class<?>[] parameterTypes;

    NetworkCode(int code, NetworkCodeType type, Class<?>... parameterTypes) {
        this.code = code;
        this.type = type;
        this.parameterTypes = parameterTypes;
    }

    public int getCode() {
        return this.code;
    }

    public NetworkCodeType getTrafficType() {
        return this.type;
    }

    public Class<?>[] getParameterTypes() {
        return this.parameterTypes.clone();
    }

    public int getParameterCount() {
        return this.parameterTypes.length;
    }

    public boolean isAllowedToServer() {
        return type == NetworkCodeType.CLIENT_TO_SERVER || type == NetworkCodeType.BOTH;
    }

    public boolean isAllowedToClient() {
        return type == NetworkCodeType.SERVER_TO_CLIENT || type == NetworkCodeType.BOTH;
    }

    public static NetworkCode getByCode(int code) {
        for (NetworkCode _code : NetworkCode.values()) {
            if (_code.code == code) {
                return _code;
            }
        }
        return null;
    }

    public enum NetworkCodeType {
        CLIENT_TO_SERVER,
        SERVER_TO_CLIENT,
        BOTH
    }
}
