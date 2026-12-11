package com.main;

public class Table implements Runnable{
    private Message message;

    public Table(Message message) {
        this.message=message;
    }

    @Override
    public void run() {
        String tname=Thread.currentThread().getName();
        if(tname.equals("raju")) {
            message.send(tname);
        }else {
            message.receive(tname);
        }
    }
}
