package general.network;

public enum NetworkCode {

    // parameter: username
    CLIENT_CONNECT(0x1, NetworkCodeType.CLIENT_TO_SERVER, String.class);

    private int code;
    private NetworkCodeType type;

    NetworkCode(int code, NetworkCodeType type, Class<?>... values) {
        this.code = code;
        this.type = type;
    }

    public int getCode() {
        return this.code;
    }

    public NetworkCodeType getTrafficType() {
        return this.type;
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
