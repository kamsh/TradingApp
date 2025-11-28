package com.example.tradingapp.presentation.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tradingapp.R;
import com.example.tradingapp.domain.entity.Stock;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class StockAdapter extends RecyclerView.Adapter<StockAdapter.StockViewHolder> {
    private List<Stock> stocks = new ArrayList<>();
    private final DecimalFormat priceFormat = new DecimalFormat("$#,##0.00");
    private final DecimalFormat percentFormat = new DecimalFormat("#0.00%");

    @NonNull
    @Override
    public StockViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_stock, parent, false);
        return new StockViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StockViewHolder holder, int position) {
        Stock stock = stocks.get(position);
        holder.bind(stock);
    }

    @Override
    public int getItemCount() {
        return stocks.size();
    }

    public void updateStocks(List<Stock> newStocks) {
        this.stocks = newStocks;
        notifyDataSetChanged();
    }

    class StockViewHolder extends RecyclerView.ViewHolder {
        private final TextView symbolText;
        private final TextView nameText;
        private final TextView priceText;
        private final TextView changeText;
        private final TextView sharesText;
        private final TextView valueText;

        public StockViewHolder(@NonNull View itemView) {
            super(itemView);
            symbolText = itemView.findViewById(R.id.tv_symbol);
            nameText = itemView.findViewById(R.id.tv_name);
            priceText = itemView.findViewById(R.id.tv_price);
            changeText = itemView.findViewById(R.id.tv_change);
            sharesText = itemView.findViewById(R.id.tv_shares);
            valueText = itemView.findViewById(R.id.tv_value);
        }

        public void bind(Stock stock) {
            symbolText.setText(stock.getSymbol());
            nameText.setText(stock.getName());
            priceText.setText(priceFormat.format(stock.getCurrentPrice()));
            
            double changePercent = stock.getDailyChangePercent() / 100;
            String changeText = priceFormat.format(stock.getDailyChange()) + " (" + percentFormat.format(changePercent) + ")";
            this.changeText.setText(changeText);
            this.changeText.setTextColor(stock.getDailyChange() >= 0 ? 
                itemView.getContext().getColor(android.R.color.holo_green_dark) :
                itemView.getContext().getColor(android.R.color.holo_red_dark));
            
            sharesText.setText(stock.getShares() + " shares");
            valueText.setText(priceFormat.format(stock.getTotalValue()));
        }
    }
}