package com.pluralsight;

import com.pluralsight.finance.*;

import java.util.Scanner;

public class PortfolioApp {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Portfolio portfolio = new Portfolio("Personal", "Alwin");

        int response = askUserInt("""
                Would you like to add an asset to your portfolio?
                
                1) Yes
                2) No
                
                """);

        switch (response) {
            case 1:
                addAsset(portfolio);
                break;
            default:
                break;
        }

    }

    public static int askUserInt(String question) {
        System.out.println(question);
        int response = scanner.nextInt();
        scanner.nextLine();
        return response;
    }

    public static String askUserStr(String question) {
        System.out.println(question);
        String response = scanner.nextLine();
        return response;
    }

    public static double askUserDouble(String question) {
        System.out.println(question);
        double response = scanner.nextDouble();
        scanner.nextLine();
        return response;
    }

    public static void addAsset(Portfolio portfolio) {
        int response = askUserInt("""
                What kind of asset would you like to add?
                
                1) Bank Account
                2) Credit Card
                3) Gold
                4) House
                5) Jewelry
                
                """);

        Valuable asset;

        switch (response) {
            case 1, 2:
                String name = askUserStr("Please provide the name of the asset: ");
                String accountName = askUserStr("Please provide the account name: ");
                double balance = Math.abs(askUserDouble("Please provide the balance: "));

                if (response == 1) {
                    asset = new BankAccount(name, accountName, balance);
                } else {
                    asset = new CreditCard(name, accountName, balance);
                }

                portfolio.add(asset);
                break;

            case 3:

                double weight = askUserDouble("What is the weight of gold?");

                portfolio.add(new Gold(weight));
                break;

            case 4:
                int yearBuilt = askUserInt("What year was the House built?");
                int squareFeet = askUserInt("How many square feet is the House?");
                int bedrooms = askUserInt("how many bedrooms?");

                portfolio.add(new House(yearBuilt, squareFeet, bedrooms));
                break;

            case 5:
                String nameJewelry = askUserStr("What is the name of the jewelry?");
                double karat = askUserDouble("How many karats is it?");

                portfolio.add(new Jewelry(nameJewelry, karat));
                break;

            default:
                System.out.println("Error, incorrect input!");
        }
    }

}
