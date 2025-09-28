package com.ramiro.lottery;

import java.util.ArrayList;
import java.util.List;

public class StationeryStore implements CustomerLottery {
    private final String storeName = "Stationery";
    private final List<CustomerEntry> entries = new ArrayList<>();

    @Override
    public void enrollData(String name, String phone) {
        entries.add(new CustomerEntry(name, phone));
        System.out.printf("[%s] Enrolled: %s (%s)%n", storeName, name, phone);
    }

    @Override
    public void announceResult(int winningNumber) {
        System.out.printf("[%s] Winning number is: %d%n", storeName, winningNumber);
    }

    public List<CustomerEntry> getEntries() { return entries; }
}