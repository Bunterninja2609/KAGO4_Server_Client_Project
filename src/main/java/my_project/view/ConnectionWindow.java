package my_project.view;

import javax.swing.*;
import java.awt.*;
import java.net.InetAddress;
import java.net.*;

public class ConnectionWindow {
    private JTabbedPane tabbedPaneServerClient;
    private JPanel mainPanel;
    private JPanel serverPanel;
    private JPanel clientPanel;
    private JButton joinButton;
    private JButton startButton;
    private JLabel serverIpDisplay;
    private JTextField serverPortSelection;
    private JTextField clientPortField;
    private JTextField clientIpInputField;
    public ConnectionWindow(){

        try{
            displayServerIP();
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        }
    }
    private void displayServerIP() throws UnknownHostException {
        serverIpDisplay.setText(InetAddress.getLocalHost().getHostAddress());
    }

    public JPanel getMainPane() {
        return mainPanel;
    }
}
