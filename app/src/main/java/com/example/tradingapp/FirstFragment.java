package com.example.tradingapp;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tradingapp.data.repository.PortfolioRepositoryImpl;
import com.example.tradingapp.databinding.FragmentFirstBinding;
import com.example.tradingapp.domain.entity.Portfolio;
import com.example.tradingapp.domain.usecase.GetPortfolioUseCase;
import com.example.tradingapp.presentation.home.HomeViewModel;
import com.example.tradingapp.presentation.home.StockAdapter;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class FirstFragment extends Fragment {

    private FragmentFirstBinding binding;
    private HomeViewModel viewModel;
    private StockAdapter stockAdapter;
    private final DecimalFormat priceFormat = new DecimalFormat("$#,##0.00");
    private final DecimalFormat percentFormat = new DecimalFormat("#0.00%");

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {
        binding = FragmentFirstBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        setupViewModel();
        setupRecyclerView();
        setupChart();
        observeViewModel();
    }

    private void setupViewModel() {
        GetPortfolioUseCase useCase = new GetPortfolioUseCase(new PortfolioRepositoryImpl());
        viewModel = new HomeViewModel(useCase);
    }

    private void setupRecyclerView() {
        stockAdapter = new StockAdapter();
        RecyclerView recyclerView = binding.rvStocks;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(stockAdapter);
    }

    private void setupChart() {
        LineChart chart = binding.portfolioChart;
        
        // Sample data for portfolio performance
        List<Entry> entries = new ArrayList<>();
        entries.add(new Entry(0f, 45000f));
        entries.add(new Entry(1f, 46200f));
        entries.add(new Entry(2f, 45800f));
        entries.add(new Entry(3f, 47100f));
        entries.add(new Entry(4f, 48300f));
        entries.add(new Entry(5f, 47900f));
        entries.add(new Entry(6f, 49200f));
        
        LineDataSet dataSet = new LineDataSet(entries, "Portfolio Value");
        dataSet.setColor(Color.BLUE);
        dataSet.setLineWidth(2f);
        dataSet.setCircleColor(Color.BLUE);
        dataSet.setCircleRadius(4f);
        dataSet.setFillColor(Color.BLUE);
        dataSet.setDrawFilled(true);
        dataSet.setFillAlpha(30);
        
        LineData lineData = new LineData(dataSet);
        chart.setData(lineData);
        chart.getDescription().setEnabled(false);
        chart.getLegend().setEnabled(false);
        chart.getXAxis().setEnabled(false);
        chart.getAxisRight().setEnabled(false);
        chart.invalidate();
    }

    private void observeViewModel() {
        viewModel.getPortfolio().observe(getViewLifecycleOwner(), this::updateUI);
    }

    private void updateUI(Portfolio portfolio) {
        if (portfolio == null) return;
        
        // Update portfolio summary
        TextView portfolioValue = binding.tvPortfolioValue;
        TextView portfolioChange = binding.tvPortfolioChange;
        
        portfolioValue.setText(priceFormat.format(portfolio.getTotalValue()));
        
        double changePercent = portfolio.getTotalDailyChangePercent() / 100;
        String changeText = priceFormat.format(portfolio.getTotalDailyChange()) + 
                " (" + percentFormat.format(changePercent) + ")";
        portfolioChange.setText(changeText);
        portfolioChange.setTextColor(portfolio.getTotalDailyChange() >= 0 ? 
                getContext().getColor(android.R.color.holo_green_dark) :
                getContext().getColor(android.R.color.holo_red_dark));
        
        // Update stocks list
        stockAdapter.updateStocks(portfolio.getStocks());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}