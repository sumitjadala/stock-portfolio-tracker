package com.stock.portfolio.tracker.dto;

public class TransactionRequestDto {
    private String stockSymbol;
    private String type;
    private int shares;
    private double pricePerShare;
    private String date; // ISO string from frontend
    private double transactionAmount;

    public String getStockSymbol() { return stockSymbol; }
    public void setStockSymbol(String stockSymbol) { this.stockSymbol = stockSymbol; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public int getShares() { return shares; }
    public void setShares(int shares) { this.shares = shares; }
    public double getPricePerShare() { return pricePerShare; }
    public void setPricePerShare(double pricePerShare) { this.pricePerShare = pricePerShare; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public double getTransactionAmount() { return transactionAmount; }
    public void setTransactionAmount(double transactionAmount) { this.transactionAmount = transactionAmount; }
}
