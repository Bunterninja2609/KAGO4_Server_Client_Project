package general.model.network;

import general.model.Player;

/**
 * Das, was andere Clients über einen User wissen dürfen: ID und Name
 * (ohne IP und Port, die bleiben auf dem Server).
 */
public record UserData(int id, String username) {

    public static UserData of(Player player) {
        return new UserData(player.getiD(), player.getName());
    }
}
