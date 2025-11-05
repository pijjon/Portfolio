package com.pluralsight.finance;

import java.util.List;

public class Portfolio {
    private String name;
    private String owner;
    private List<Valuable> assets;

    public Portfolio(String name, String owner) {
        this.name = name;
        this.owner = owner;
    }


    public void add(Valuable asset) {
        assets.add(asset);
    }

    public double getValue() {
        double sum = 0;
        for (Valuable asset : assets) {
            sum += asset.getValue();
        }
        return sum;
    }

    public Valuable getMostValuable() {
        Valuable currentMostValuable = null;
        for (Valuable asset : assets) {
            if (currentMostValuable == null || asset.getValue() > currentMostValuable.getValue()) {
                currentMostValuable = asset;
            }
        }
        return currentMostValuable;
    }

    public Valuable getLeastValuable() {
        Valuable currentLeastValuable = null;
        for (Valuable asset : assets) {
            if (currentLeastValuable == null || asset.getValue() < currentLeastValuable.getValue()) {
                currentLeastValuable = asset;
            }
        }
        return currentLeastValuable;
    }
}
