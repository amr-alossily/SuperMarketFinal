package com.example.supermarketfinal;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TransactionDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_transaction_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        int transId = getIntent().getIntExtra("transId", -1);
        if (transId == -1) {
            Toast.makeText(this, "Transaction not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        TextView tvDetailsTitle = findViewById(R.id.tvDetailsTitle);
        tvDetailsTitle.setText("Transaction #" + transId);

        List<TransactionDetail> filteredList = new ArrayList<>();
        for (TransactionDetail detail : DataSource.getDetails()) {
            if (detail.getTransId() == transId) {
                filteredList.add(detail);
            }
        }
        RecyclerView rvDetails = findViewById(R.id.rvDetails);
        rvDetails.setLayoutManager(new LinearLayoutManager(this));
        rvDetails.setAdapter(new TransactionDetailAdapter(filteredList));
        TextView tvDetailsTax = findViewById(R.id.tvDetailsTax);
        TextView tvDetailsDiscount = findViewById(R.id.tvDetailsDiscount);
        TextView tvDetailsNetTotal = findViewById(R.id.tvDetailsNetTotal);
        tvDetailsTax.setText("Total Tax: " + String.format(Locale.US, "%.2f", DataSource.calculateTax(transId)));
        tvDetailsDiscount.setText("Total Discount: " + String.format(Locale.US, "%.2f", DataSource.calculateDiscount(transId)));
        tvDetailsNetTotal.setText("Net Total: " + String.format(Locale.US, "%.2f", DataSource.calculateNetTotal(transId)));
    }
}