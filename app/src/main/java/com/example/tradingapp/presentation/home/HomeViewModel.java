package com.example.tradingapp.presentation.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.tradingapp.domain.entity.Portfolio;
import com.example.tradingapp.domain.usecase.GetPortfolioUseCase;

public class HomeViewModel extends ViewModel {
    private final GetPortfolioUseCase getPortfolioUseCase;
    private final MutableLiveData<Portfolio> portfolio = new MutableLiveData<>();

    public HomeViewModel(GetPortfolioUseCase getPortfolioUseCase) {
        this.getPortfolioUseCase = getPortfolioUseCase;
        loadPortfolio();
    }

    public LiveData<Portfolio> getPortfolio() {
        return portfolio;
    }

    private void loadPortfolio() {
        Portfolio portfolioData = getPortfolioUseCase.execute();
        portfolio.setValue(portfolioData);
    }

    public void refreshPortfolio() {
        loadPortfolio();
    }
}