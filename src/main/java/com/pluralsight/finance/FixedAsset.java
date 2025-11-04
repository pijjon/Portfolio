package com.pluralsight.finance;

public abstract class FixedAsset implements Valuable {
    private String name;
    protected double marketValue;

    public FixedAsset(String name, double marketValue) {
        this.name = name;
        this.marketValue = marketValue;
    }

     public abstract double getValue();

}
