package general.network;

public record NetworkResponse<T>(NetworkCode code, T... data) { }
