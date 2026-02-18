package com.tsix.lanmessagerie.model;

import java.util.List;

public class AppState {
    private static final AppState instance = new AppState();
    private Identity myIdentity;
    private List<Identity> peers;
    private AppState(){}
    public static AppState getInstance() {
        return instance;
    }
    public Identity getMyIdentity() {
        return myIdentity;
    }
    public void setMyIdentity(Identity myIdentity) {
        this.myIdentity = myIdentity;
    }
}
