package org.example;

public class Main {
    public static void main(String[] args) {

        int income = 33000;
        int rent = 9800;
        int food = 3500;
        int transport = 1200;

        int totalCosts = rent + food + transport;
        int leftOver = income - totalCosts;

        System.out.println("Lön: " + income + " kr");
        System.out.println("Totala kostnader: " + totalCosts + " kr");
        System.out.println("Kvar efter kostnader: " + leftOver + " kr");
    }
}