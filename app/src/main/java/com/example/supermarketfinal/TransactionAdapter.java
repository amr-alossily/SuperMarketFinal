package com.example.supermarketfinal;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Locale;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder> {
    private List<Transaction> transactionList;

    public TransactionAdapter(List<Transaction> transactionList) {
        this.transactionList = transactionList;
    }

    @NonNull
    @Override
    public TransactionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.transaction_row, parent, false);
        return new TransactionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TransactionViewHolder holder, int position) {
        Transaction transaction = transactionList.get(position);
        holder.tvTransId.setText(String.valueOf(transaction.getTransId()));
        holder.tvCreationDate.setText(transaction.getCreationDate());
        holder.tvEmpId.setText(String.valueOf(transaction.getEmpId()));
        holder.tvNetTotal.setText(String.format(Locale.US, "%.2f", transaction.getNetTotal()));
        holder.tvTransTax.setText(String.format(Locale.US, "%.2f", transaction.getTax()));
        holder.tvTransDiscount.setText(String.format(Locale.US, "%.2f", transaction.getDiscount()));
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), TransactionDetailsActivity.class);
            intent.putExtra("transId", transaction.getTransId());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }

    public static class TransactionViewHolder extends RecyclerView.ViewHolder {
        TextView tvTransId, tvCreationDate, tvEmpId, tvNetTotal, tvTransTax, tvTransDiscount;

        public TransactionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTransId = itemView.findViewById(R.id.tvTransId);
            tvCreationDate = itemView.findViewById(R.id.tvCreationDate);
            tvEmpId = itemView.findViewById(R.id.tvEmpId);
            tvNetTotal = itemView.findViewById(R.id.tvNetTotal);
            tvTransTax = itemView.findViewById(R.id.tvTransTax);
            tvTransDiscount = itemView.findViewById(R.id.tvTransDiscount);
        }
    }
}