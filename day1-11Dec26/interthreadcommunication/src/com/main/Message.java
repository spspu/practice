package com.main;

public class Message {
    private boolean isSent=false;

    public synchronized void send(String tname) {
        for(int i=1; i<=10; i++) {
            while(isSent==true) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println(tname+" send message ");
            notify();
            isSent=true;
        }
    }

    public synchronized void receive(String tname) {
        for(int i=1; i<=10; i++) {
            while(isSent==false) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println(tname+" message receive ");
            notify();
            isSent=false;
        }
    }
}
