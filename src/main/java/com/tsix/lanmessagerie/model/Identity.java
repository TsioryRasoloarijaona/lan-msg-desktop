package com.tsix.lanmessagerie.model;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;
import java.util.Enumeration;

public class Identity {
    private final String ipAddress;
    private final String username;
    private final String id;
    private final int discoveryPort = 8888;
    private final String broadcastAddress;

    public Identity(String username , String ipAddress , String broadcastAddress)  {
        this.ipAddress = ipAddress;
        this.username = username;
        this.id = username + "@" + ipAddress;
        this.broadcastAddress = broadcastAddress;
    }

    public String getIpAddress() {
        return ipAddress;
    }
    public String getUsername() {
        return username;
    }

    @Override
    public String toString() {
        return ipAddress + "@" + username;
    }





}
