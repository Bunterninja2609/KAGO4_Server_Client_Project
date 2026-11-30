package my_project.control;

    /*
     "@" splits commands from each other
     ":" splits command from Data
     */
public class Parser {
    public static String[] parseInputIntoCommands(String input) {
        String[] commands = input.split("@");

        return commands;
    }
    public static void processCommands(String[] commands) {
        for (String command : commands) {
            processCommand(command);
        }
    }
    public static void processCommand(String command) {
        String[] tokens = command.split(":");
        switch (tokens[0]) {
            case "SYNC-NO":
            case "SAY":
            default:
                break;
        }
    }
}
