package general.model;

public class Player {

    private String name;
    private int iD;
    private String IP;
    private int port;
    private int budget;

    public Player(int iD, String name, String IP, int port) {
        this.iD = iD;
        this.name = name;
        this.IP = IP;
        this.port = port;
        budget = 0;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public int getiD() {
        return iD;
    }

    public void setiD(int iD) {
        this.iD = iD;
    }
    public String getIP() {
        return IP;
    }
    public void setIP(String iP) {
        IP = iP;
    }
    public int getPort() {
        return port;
    }
    public void setPort(int port) {
        this.port = port;
    }
    public int getBudget() {
        return budget;
    }


}
