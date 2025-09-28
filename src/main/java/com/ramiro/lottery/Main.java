package com.ramiro.lottery;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        CustomerLottery stationery = new StationeryStore();
        CustomerLottery computer = new ComputerStore();

        // Enroll customers from both stores
        stationery.enrollData("Alice", "600111222");
        computer.enrollData("Bob", "600333444");
        stationery.enrollData("Cara", "600555666");

        // EXTRA: random draw (1..1000) and announce in both stores
        int winning = new Random().nextInt(1000) + 1;
        stationery.announceResult(winning);
        computer.announceResult(winning);
    }
}
