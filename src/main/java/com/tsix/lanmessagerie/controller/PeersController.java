package com.tsix.lanmessagerie.controller;

import com.tsix.lanmessagerie.model.Identity;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

import java.net.UnknownHostException;
import java.util.List;

public class PeersController {
    @FXML
    public VBox peersList;
    @FXML
    private void initialize()  {
        Identity id1 = new Identity("test" , "192.212" , "") ;
        Identity id2 = new Identity("test2" , "192.212.1" , "") ;
        List<Identity> peers = List.of(id1 , id2) ;
        peers.forEach(peer -> peersList.getChildren().add(buildPeerRow(peer)));
    }

    private HBox buildPeerRow(Identity identity){
        HBox root = new HBox() ;
        root.getStyleClass().add("hbox-divider") ;
        root.setAlignment(Pos.CENTER_LEFT);
        root.setPadding(new Insets(0 ,0,5,0));

        Text label = new Text(identity.getUsername() + "@" + identity.getIpAddress()) ;
        label.setId("peerLabel");
        label.setFill(Paint.valueOf("#e6edf7"));
        label.setFont(Font.font("monospaced", 13));

        Region spacer = new Region() ;
        HBox.setHgrow(spacer , Priority.ALWAYS);
        Button accept = new Button("Accept") ;
        accept.getStyleClass().add("btn-accept") ;
        accept.setOnAction(e -> System.out.println("request"));
        HBox right = new HBox(5 , accept) ;
        right.setAlignment(Pos.CENTER_RIGHT);
        root.getChildren().addAll(label , spacer , right) ;
        return root ;

    }
}
