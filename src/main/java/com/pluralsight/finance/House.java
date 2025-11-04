package com.pluralsight.finance;

public class House extends FixedAsset {

    private int yearBuilt;
    private int squareFeet;
    private int bedrooms;

    public House(int yearBuilt, int squareFeet, int bedrooms) {
        super("House", squareFeet * 100 + 10000 * bedrooms);
        this.yearBuilt = yearBuilt;
    }


    @Override
    public double getValue() {
        return marketValue;
    }
}
