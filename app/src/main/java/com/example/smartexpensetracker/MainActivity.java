package com.example.smartexpensetracker;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private TransactionManager transactionManager;

    private EditText etDescription;
    private EditText etAmount;
    private EditText etCategory;
    private RadioButton rbIncome;
    private Spinner spFilter;
    private TextView tvBalance;
    private TextView tvCategoryTotal;
    private TextView tvTransactions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        transactionManager = new TransactionManager();

        bindViews();
        setupFilterSpinner();
        setupAddButton();
        updateUi();
    }

    private void bindViews() {
        etDescription = findViewById(R.id.etDescription);
        etAmount = findViewById(R.id.etAmount);
        etCategory = findViewById(R.id.etCategory);
        rbIncome = findViewById(R.id.rbIncome);
        spFilter = findViewById(R.id.spFilter);
        tvBalance = findViewById(R.id.tvBalance);
        tvCategoryTotal = findViewById(R.id.tvCategoryTotal);
        tvTransactions = findViewById(R.id.tvTransactions);
    }

    private void setupFilterSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.filter_options,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spFilter.setAdapter(adapter);
        spFilter.setSelection(0);
        spFilter.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                updateUi();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
            }
        });
    }

    private void setupAddButton() {
        Button btnAdd = findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(v -> {
            String description = etDescription.getText().toString();
            String amountText = etAmount.getText().toString();
            String category = etCategory.getText().toString();
            Transaction.Type type = rbIncome.isChecked() ? Transaction.Type.INCOME : Transaction.Type.EXPENSE;

            try {
                int amount = Integer.parseInt(amountText.trim());
                transactionManager.addTransaction(description, amount, category, type);
                clearForm();
                updateUi();
                Toast.makeText(this, R.string.add_success, Toast.LENGTH_SHORT).show();
            } catch (NumberFormatException e) {
                Toast.makeText(this, R.string.invalid_amount, Toast.LENGTH_SHORT).show();
            } catch (IllegalArgumentException e) {
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateUi() {
        int balance = transactionManager.getBalance();
        tvBalance.setText(getString(R.string.total_balance, balance));

        String categoryInput = etCategory.getText().toString();
        if (categoryInput.trim().isEmpty()) {
            tvCategoryTotal.setText(getString(R.string.total_category_empty));
        } else {
            int totalByCategory = transactionManager.getTotalByCategory(categoryInput);
            tvCategoryTotal.setText(getString(R.string.total_category, categoryInput.trim(), totalByCategory));
        }

        List<Transaction> filteredTransactions = getFilteredTransactions();
        tvTransactions.setText(buildTransactionListText(filteredTransactions));
    }

    private List<Transaction> getFilteredTransactions() {
        int selectedPosition = spFilter.getSelectedItemPosition();
        if (selectedPosition == 1) {
            return transactionManager.filterTransactions(Transaction.Type.INCOME);
        }
        if (selectedPosition == 2) {
            return transactionManager.filterTransactions(Transaction.Type.EXPENSE);
        }
        return transactionManager.filterTransactions(null);
    }

    private String buildTransactionListText(List<Transaction> transactions) {
        if (transactions.isEmpty()) {
            return getString(R.string.no_transaction);
        }

        StringBuilder builder = new StringBuilder();
        for (Transaction transaction : transactions) {
            builder.append("- ")
                    .append(transaction.getType() == Transaction.Type.INCOME ? "[+ ] " : "[- ] ")
                    .append(transaction.getDescription())
                    .append(" | ")
                    .append(transaction.getCategory())
                    .append(" | ")
                    .append(transaction.getAmount())
                    .append("\n");
        }

        return builder.toString().trim();
    }

    private void clearForm() {
        etDescription.setText("");
        etAmount.setText("");
    }
}
