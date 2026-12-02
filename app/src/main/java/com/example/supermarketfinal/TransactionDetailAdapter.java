package com.example.supermarketfinal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Locale;

public class TransactionDetailAdapter extends RecyclerView.Adapter<TransactionDetailAdapter.DetailViewHolder> {
    private List<TransactionDetail> detailList;

    public TransactionDetailAdapter(List<TransactionDetail> detailList) {
        this.detailList = detailList;
    }

    @NonNull
    @Override
    public DetailViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.detail_row, parent, false);
        return new DetailViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DetailViewHolder holder, int position) {
        TransactionDetail detail = detailList.get(position);
        holder.tvDetailItemName.setText(DataSource.getItemName(detail.getItemId()));
        holder.tvDetailQty.setText(String.valueOf(detail.getQty()));
        holder.tvDetailPrice.setText(String.format(Locale.US, "%.2f", DataSource.getItemPrice(detail.getItemId())));
        holder.tvDetailTax.setText(String.format(Locale.US, "%.2f", detail.getTax()));
        holder.tvDetailDiscount.setText(String.format(Locale.US, "%.2f", detail.getDiscount()));
        holder.tvDetailTotal.setText(String.format(Locale.US, "%.2f", DataSource.calculateLineTotal(detail)));
    }

    @Override
    public int getItemCount() {
        return detailList.size();
    }

    public static class DetailViewHolder extends RecyclerView.ViewHolder {
        TextView tvDetailItemName, tvDetailQty, tvDetailPrice, tvDetailTax, tvDetailDiscount, tvDetailTotal;

        public DetailViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDetailItemName = itemView.findViewById(R.id.tvDetailItemName);
            tvDetailQty = itemView.findViewById(R.id.tvDetailQty);
            tvDetailPrice = itemView.findViewById(R.id.tvDetailPrice);
            tvDetailTax = itemView.findViewById(R.id.tvDetailTax);
            tvDetailDiscount = itemView.findViewById(R.id.tvDetailDiscount);
            tvDetailTotal = itemView.findViewById(R.id.tvDetailTotal);
        }
    }
}