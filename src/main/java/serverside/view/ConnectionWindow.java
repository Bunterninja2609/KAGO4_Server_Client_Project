package serverside.view;

import KAGO_framework.control.MainController;
import general.Config;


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

    private JSpinner AircraftCarrierInput;
    private JSpinner DestroyerInput;
    private JSpinner HelipadInput;
    private JSpinner GunboatInput;
    private JSpinner subgridsPerPlayerSpinner;
    private JSpinner subgridHeightSpinner;
    private JSpinner subgridsWidthSpinner;

    private JTextField playerNameInput;
    private JTextField sendMessage;
    private JButton sendButton;
    private JTextField hostNameInput;
    private JSpinner startingBudget;
    private JSpinner budgetPerRoundInput;

    public ConnectionWindow(){

        try{
            displayServerIP();
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        }
        //Joining as Server
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Config.SERVER_IP = serverIpDisplay.getText();
                Config.SERVER_PORT = Integer.parseInt(serverPortSelection.getText());
                Config.IS_SERVER = true;
                Config.USERNAME = hostNameInput.getText();

                configurePreGameSettings();

                Config.STARTING_BUDGET = (Integer) startingBudget.getValue();
                Config.BUDGET_PER_ROUND = Math.max((Integer) budgetPerRoundInput.getValue(), 1);


                MainController.startFramework();

                //server = new GameServer(Integer.parseInt(serverPortSelection.getText().trim()));
                //client = new GameClient(serverIpDisplay.getText(), Integer.parseInt(serverPortSelection.getText().trim()));
            }
        });
        //Joining as Client
        joinButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Config.SERVER_IP = clientIpInputField.getText();
                Config.SERVER_PORT = Integer.parseInt(clientPortField.getText());
                Config.USERNAME = playerNameInput.getText();

                configurePreGameSettings();


                MainController.startFramework();
                //client = new GameClient(clientIpInputField.getText().trim() ,Integer.parseInt(clientPortField.getText().trim()));
            }
        });
    }

    private void configurePreGameSettings(){
        Config.SUBGRIDS_AMOUNT = (int)subgridsPerPlayerSpinner.getValue();
        Config.SUBGRID_HEIGHT = (int)subgridHeightSpinner.getValue();
        Config.SUBGRID_WIDTH = (int)subgridsWidthSpinner.getValue();

        Config.DESTROYERS_AMOUNT = (int)DestroyerInput.getValue();
        Config.HELIPAD_AMOUNT = (int)HelipadInput.getValue();
        Config.GUNBOAT_AMOUNT = (int)GunboatInput.getValue();
    }

    private void displayServerIP() throws UnknownHostException {
        serverIpDisplay.setText(InetAddress.getLocalHost().getHostAddress());
    }

    public JPanel getMainPane() {
        return mainPanel;
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
    }

    // TODO: Für die Spinner und inputs minimum und maximum erstellen
}
