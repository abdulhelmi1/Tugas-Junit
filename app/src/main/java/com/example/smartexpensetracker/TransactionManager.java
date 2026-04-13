package com.example.smartexpensetracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TransactionManager {
    private final List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(String description, int amount, String category, Transaction.Type type) {
        validateInput(description, amount, category, type);
        transactions.add(new Transaction(description.trim(), amount, category.trim(), type));
    }

    public void validateInput(String description, int amount, String category, Transaction.Type type) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Deskripsi tidak boleh kosong");
        }

        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Kategori tidak boleh kosong");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Nominal harus lebih dari 0");
        }

        if (type == null) {
            throw new IllegalArgumentException("Tipe transaksi wajib dipilih");
        }
    }

    public int getBalance() {
        int total = 0;
        for (Transaction transaction : transactions) {
            total += transaction.getType() == Transaction.Type.INCOME
                    ? transaction.getAmount()
                    : -transaction.getAmount();
        }
        return total;
    }

    public int getTotalByCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Kategori pencarian tidak boleh kosong");
        }

        int total = 0;
        for (Transaction transaction : transactions) {
            if (transaction.getCategory().equalsIgnoreCase(category.trim())) {
                total += transaction.getType() == Transaction.Type.INCOME
                        ? transaction.getAmount()
                        : -transaction.getAmount();
            }
        }
        return total;
    }

    public List<Transaction> filterTransactions(Transaction.Type type) {
        if (type == null) {
            return getAllTransactions();
        }

        List<Transaction> result = new ArrayList<>();
        for (Transaction transaction : transactions) {
            if (transaction.getType() == type) {
                result.add(transaction);
            }
        }
        return result;
    }

    public List<Transaction> getAllTransactions() {
        return Collections.unmodifiableList(transactions);
    }
}
