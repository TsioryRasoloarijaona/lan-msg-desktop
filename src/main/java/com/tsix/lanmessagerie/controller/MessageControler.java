package com.tsix.lanmessagerie.controller;

import com.tsix.lanmessagerie.model.AppState;
import com.tsix.lanmessagerie.model.Identity;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;

import java.io.IOException;
import java.util.Objects;

public class MessageControler {
    @FXML
    public Text identity;
    @FXML
    public StackPane contentPane;
    @FXML
    public Button chatBtn , reqBtn , peersBtn;

    private Parent chatView , requestView , peersView;

    @FXML
    private void initialize() throws IOException {
        setIdentity();
        peersView = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/tsix/lanmessagerie/peers-pan.fxml")));
        requestView = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/tsix/lanmessagerie/request-pane.fxml")));
        chatView = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/tsix/lanmessagerie/chat-pane.fxml")));
        contentPane.getChildren().setAll(chatView);
        setActiveBtn(chatBtn);
        System.out.println(chatBtn.getStyleClass());
    }

    @FXML
    public void switchToChat(){
        contentPane.getChildren().setAll(chatView);
        setActiveBtn(chatBtn);
    }

    @FXML
    public void switchToRequest(){
        contentPane.getChildren().setAll(requestView);
        setActiveBtn(reqBtn);
    }
    @FXML
    public void switchToPeers(){
        contentPane.getChildren().setAll(peersView);
        setActiveBtn(peersBtn);
    }

    private void setActiveBtn(Button btn){
        chatBtn.getStyleClass().remove("active");
        peersBtn.getStyleClass().remove("active");
        reqBtn.getStyleClass().remove("active");
        if(!btn.getStyleClass().contains("active")){
            btn.getStyleClass().add("active");
        }
    }

    private void setIdentity(){
        Identity id = AppState.getInstance().getMyIdentity();
        identity.setText(id.getUsername() + "@"+ id.getIpAddress()) ;
    }


}
