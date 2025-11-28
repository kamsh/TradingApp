package com.example.tradingapp.domain.entity;

import java.util.List;

public class Portfolio {
    private final List<Stock> stocks;

    public Portfolio(List<Stock> stocks) {
        this.stocks = stocks;
    }

    public List<Stock> getStocks() { return stocks; }

    public double getTotalValue() {
        return stocks.stream().mapToDouble(Stock::getTotalValue).sum();
    }

    public double getTotalDailyChange() {
        return stocks.stream().mapToDouble(stock -> stock.getDailyChange() * stock.getShares()).sum();
    }

    public double getTotalDailyChangePercent() {
        double previousValue = getTotalValue() - getTotalDailyChange();
        return previousValue != 0 ? (getTotalDailyChange() / previousValue) * 100 : 0;
    }
}