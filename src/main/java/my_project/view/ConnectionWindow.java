package my_project.view;

import KAGO_framework.control.MainController;
import my_project.control.GameClient;
import my_project.control.GameServer;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
    private JSpinner spinner1;
    private JSpinner spinner2;
    private JSpinner spinner3;
    private JSpinner spinner4;
    private JSpinner spinner5;
    private JSpinner spinner6;
    private JSpinner spinner7;
    private JTextField PlayerNameTextField;
    private JTextField sendMessage;
    private JButton sendButton;

    private GameServer server;
    private GameClient client;

    public ConnectionWindow(){

        try{
            displayServerIP();
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        }
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MainController.startFramework();
                server = new GameServer(Integer.parseInt(serverPortSelection.getText().trim()));
                client = new GameClient(serverIpDisplay.getText(), Integer.parseInt(serverPortSelection.getText().trim()));
            }
        });
        joinButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MainController.startFramework();
                client = new GameClient(clientIpInputField.getText().trim() ,Integer.parseInt(clientPortField.getText().trim()));
            }
        });
    }
    private void displayServerIP() throws UnknownHostException {
        serverIpDisplay.setText(InetAddress.getLocalHost().getHostAddress());
    }

    public JPanel getMainPane() {
        return mainPanel;
    }
}
