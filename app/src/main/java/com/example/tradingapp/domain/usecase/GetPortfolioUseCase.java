package com.example.tradingapp.domain.usecase;

import com.example.tradingapp.domain.entity.Portfolio;
import com.example.tradingapp.domain.repository.PortfolioRepository;

public class GetPortfolioUseCase {
    private final PortfolioRepository repository;

    public GetPortfolioUseCase(PortfolioRepository repository) {
        this.repository = repository;
    }

    public Portfolio execute() {
        return repository.getPortfolio();
    }
}