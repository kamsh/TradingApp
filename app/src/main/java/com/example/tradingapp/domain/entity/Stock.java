package com.example.tradingapp.domain.entity;

public class Stock {
    private final String symbol;
    private final String name;
    private final double currentPrice;
    private final double previousClose;
    private final int shares;

    public Stock(String symbol, String name, double currentPrice, double previousClose, int shares) {
        this.symbol = symbol;
        this.name = name;
        this.currentPrice = currentPrice;
        this.previousClose = previousClose;
        this.shares = shares;
    }

    public String getSymbol() { return symbol; }
    public String getName() { return name; }
    public double getCurrentPrice() { return currentPrice; }
    public double getPreviousClose() { return previousClose; }
    public int getShares() { return shares; }
    
    public double getTotalValue() { return currentPrice * shares; }
    public double getDailyChange() { return currentPrice - previousClose; }
    public double getDailyChangePercent() { return (getDailyChange() / previousClose) * 100; }
}