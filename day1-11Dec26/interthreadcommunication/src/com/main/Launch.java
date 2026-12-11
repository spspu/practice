package com.main;

public class Launch {
    static void main(String[] args) {
        Message message = new Message();
        Table table = new Table(message);
        Thread t1 = new Thread(table);
        Thread t2 = new Thread(table);

        t1.setName("raju");     //consumer
        t2.setName("kaju");     //producer

        t1.start();
        t2.start();

    }
}
