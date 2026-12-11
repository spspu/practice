package com.main;

public class Launch {
    static void main(String[] args) {
        Car bmw = new bmw();
//        bmw.speed();
//        bmw.color();
//        bmw.millage();
        Car thar = new thar();
//        thar.speed();
//        thar.color();
//        thar.millage();

//        Car car = new thar(); //bmw & thar call interchangeably
//        car.speed();
//        car.color();
//        car.millage();

        //modified version
        Factory factory = new Factory();
        factory.Garage(new thar());

    }
}
