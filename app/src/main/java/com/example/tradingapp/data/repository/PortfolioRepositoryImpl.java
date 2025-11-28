package com.example.tradingapp.data.repository;

import com.example.tradingapp.domain.entity.Portfolio;
import com.example.tradingapp.domain.entity.Stock;
import com.example.tradingapp.domain.repository.PortfolioRepository;

import java.util.Arrays;
import java.util.List;

public class PortfolioRepositoryImpl implements PortfolioRepository {
    
    @Override
    public Portfolio getPortfolio() {
        List<Stock> stocks = Arrays.asList(
            new Stock("AAPL", "Apple Inc.", 150.25, 148.50, 10),
            new Stock("GOOGL", "Alphabet Inc.", 2750.80, 2720.30, 5),
            new Stock("MSFT", "Microsoft Corp.", 305.15, 302.85, 8),
            new Stock("TSLA", "Tesla Inc.", 245.67, 250.12, 12),
            new Stock("AMZN", "Amazon.com Inc.", 3380.50, 3365.25, 3)
        );
        return new Portfolio(stocks);
    }
}