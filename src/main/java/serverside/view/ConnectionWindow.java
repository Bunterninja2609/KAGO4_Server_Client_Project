package serverside.view;

import KAGO_framework.control.MainController;
import general.Config;
import serverside.control.ServerController;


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
    private JSpinner GunshipInput;
    private JSpinner subgridsPerPlayerSpinner;
    private JSpinner subgridHeightSpinner;
    private JSpinner subgridWidthSpinner;

    private JTextField playerNameInput;
    private JTextField sendMessage;
    private JButton sendButton;
    private JTextField hostNameInput;
    private JSpinner startingBudget;
    private JSpinner budgetPerRoundInput;
    private JButton launchButton;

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

        // Min. values
        SpinnerNumberModel model1 = new SpinnerNumberModel(1, 1, 5, 1);
        subgridsPerPlayerSpinner.setModel(model1);

        // Startwert height = 1 (< 5), daher muss width anfangs mindestens 5 sein
        SpinnerNumberModel model2 = new SpinnerNumberModel(10, 5, Integer.MAX_VALUE, 1);
        subgridHeightSpinner.setModel(model2);

        SpinnerNumberModel model3 = new SpinnerNumberModel(10, 1, Integer.MAX_VALUE, 1);
        subgridWidthSpinner.setModel(model3);



        // --------- ↓ Von KI geschrieben Anfang ---------

        // Wenn sich Height ändert -> Width-Minimum anpassen
        subgridHeightSpinner.addChangeListener(e -> {
            int height = (int) model2.getValue();
            if (height < 5) {
                model3.setMinimum(5);
                if ((int) model3.getValue() < 5) {
                    model3.setValue(5);
                }
            } else {
                model3.setMinimum(1);
            }
        });

        // Wenn sich Width ändert -> Height-Minimum anpassen
        subgridWidthSpinner.addChangeListener(e -> {
            int width = (int) model3.getValue();
            if (width < 5) {
                model2.setMinimum(5);
                if ((int) model2.getValue() < 5) {
                    model2.setValue(5);
                }
            } else {
                model2.setMinimum(1);
            }
        });

        // --------- ↑ Von KI geschrieben Ende ---------


        SpinnerNumberModel modelACC = new SpinnerNumberModel(1, 0, Integer.MAX_VALUE, 1);
        AircraftCarrierInput = new JSpinner(modelACC);
        SpinnerNumberModel modelD = new SpinnerNumberModel(2, 0, Integer.MAX_VALUE, 1);
        DestroyerInput = new JSpinner(modelD);
        SpinnerNumberModel modelH = new SpinnerNumberModel(3, 0, Integer.MAX_VALUE, 1);
        HelipadInput = new JSpinner(modelH);
        SpinnerNumberModel modelG = new SpinnerNumberModel(4, 0, Integer.MAX_VALUE, 1);
        GunshipInput = new JSpinner(modelG);

        launchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ServerController.Instance.startPreGame(
                        Config.SUBGRIDS_AMOUNT,Config.SUBGRID_WIDTH,Config.SUBGRID_HEIGHT,
                        Config.DESTROYERS_AMOUNT, Config.HELIPAD_AMOUNT, Config.GUNSHIP_AMOUNT, Config.AIRCRAFT_CARRIER_AMOUNT
                );
            }
        });
    }

    private void configurePreGameSettings(){
        Config.SUBGRIDS_AMOUNT = (int)subgridsPerPlayerSpinner.getValue();
        Config.SUBGRID_HEIGHT = (int)subgridHeightSpinner.getValue();
        Config.SUBGRID_WIDTH = (int) subgridWidthSpinner.getValue();

        Config.DESTROYERS_AMOUNT = (int)DestroyerInput.getValue();
        Config.HELIPAD_AMOUNT = (int)HelipadInput.getValue();
        Config.GUNSHIP_AMOUNT = (int) GunshipInput.getValue();
        Config.AIRCRAFT_CARRIER_AMOUNT = (int)AircraftCarrierInput.getValue();
    }

    private void displayServerIP() throws UnknownHostException {
        serverIpDisplay.setText(InetAddress.getLocalHost().getHostAddress());
        clientIpInputField.setText(InetAddress.getLocalHost().getHostAddress());
    }

    public JPanel getMainPane() {
        return mainPanel;
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
    }
}
