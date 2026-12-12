package general.network;

public record NetworkResponse(NetworkCode code, Object... data) {

    // z.B. String name = response.get(0);
    public <T> T get(int index) {
        return (T) data[index];
    }

    public int size() {
        return data.length;
    }
}
