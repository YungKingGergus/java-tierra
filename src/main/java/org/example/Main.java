package org.example;

import java.util.Random;

public class Main {
    public static final Random RAND = new Random();

    public static void main(String[] args) {
        Tierra tierra = new Tierra();
        tierra.runTierra(100000000, false);
    }
}