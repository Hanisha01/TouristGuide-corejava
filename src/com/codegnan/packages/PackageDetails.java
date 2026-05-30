package com.codegnan.packages;

public class PackageDetails {
    private String packageName;
    private int days;
    private double price;

    public PackageDetails(String packageName, int days, double price) {
        this.packageName = packageName;
        this.days = days;
        this.price = price;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
