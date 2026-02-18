package com.tsix.lanmessagerie.model;

public record NetOption(String ipAddress , String interfaceName , String broadcastAddress) {
     @Override
     public String toString() {
          return ipAddress + " (" + interfaceName + ")";
     }
}
