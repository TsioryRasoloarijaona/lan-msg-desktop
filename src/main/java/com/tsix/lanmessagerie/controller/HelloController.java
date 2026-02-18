package com.tsix.lanmessagerie.controller;

import com.tsix.lanmessagerie.model.AppState;
import com.tsix.lanmessagerie.model.Identity;
import com.tsix.lanmessagerie.model.NetOption;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.*;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Objects;


public class HelloController {
    @FXML
    private TextField inputUsername;
    @FXML
    private Button btnStart;
    @FXML
    private ComboBox<NetOption> inputInterfaces;

    @FXML
    private Label ipSelected ;

    @FXML
    protected void initialize() throws SocketException {
        initiateIp();
        selectedOption();
    }

    private void initiateIp() throws SocketException {
        Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces() ;
        while (interfaces.hasMoreElements()){
            NetworkInterface networkInterface = interfaces.nextElement() ;
            if (networkInterface.isLoopback() || !networkInterface.isUp() || networkInterface.isVirtual()) continue;

            List<InterfaceAddress> addressesNet = networkInterface.getInterfaceAddresses() ;

            for (InterfaceAddress address : addressesNet){
                InetAddress inetAddress = address.getAddress();
                InetAddress broadcast = address.getBroadcast();
                if(inetAddress instanceof Inet4Address){
                    inputInterfaces.getItems().add(new NetOption(inetAddress.getHostAddress(), networkInterface.getDisplayName() , broadcast.getHostAddress()));
                }
            }
        }

    }

    private NetOption selectedOption(){
        inputInterfaces.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {
                    if (newValue != null){
                        String ip = newValue.ipAddress() ;
                        String broadcast = newValue.broadcastAddress() ;
                        ipSelected.setText(ip + " (" + broadcast + ")");
                    }
                });
        return inputInterfaces.getSelectionModel().getSelectedItem();
    }

    @FXML
    private void handleStartClick(ActionEvent event) throws IOException {
        String username = inputUsername.getText() ;
        String ip = selectedOption().ipAddress() ;
        String broadcast = selectedOption().broadcastAddress() ;
        if (username.isBlank() || ip.isBlank()){
            showCyberAlert("Error", "Please fill all fields");
            return;
        }
        AppState.getInstance().setMyIdentity(new Identity(username, ip , broadcast));
        navigateTo(event);
    }

    private void navigateTo(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/tsix/lanmessagerie/chat-view.fxml"))) ;
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow() ;
        Scene scene = new Scene(root) ;
        stage.setScene(scene) ;
        stage.show() ;
    }


    public void showCyberAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.getDialogPane().getStylesheets()
                .addAll(btnStart.getScene().getStylesheets().sorted());
        alert.getDialogPane().getStyleClass().add("cyber-alert");

        alert.showAndWait();
    }



}
