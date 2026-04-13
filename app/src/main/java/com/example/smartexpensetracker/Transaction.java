package com.example.smartexpensetracker;

public class Transaction {
    public enum Type {
        INCOME,
        EXPENSE
    }

    private final String description;
    private final int amount;
    private final String category;
    private final Type type;
    private final long createdAt;

    public Transaction(String description, int amount, String category, Type type) {
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.type = type;
        this.createdAt = System.currentTimeMillis();
    }

    public String getDescription() {
        return description;
    }

    public int getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public Type getType() {
        return type;
    }

    public long getCreatedAt() {
        return createdAt;
    }
}
