package com.techforge.jdbc;

public class VehicleChallan {
    private int vehicleId;
    private String brand;
    private String challanNumber;
    private int totalNoOfChallans;
    private String challanCategory;
    private double amount;
    private String vehicleOwnerName;
    private String vehicleOwnerMobileNumber;

    public VehicleChallan(int vehicleId, String brand,
            String challanNumber, int totalNoOfChallans,
            String challanCategory, double amount,
            String vehicleOwnerName, String vehicleOwnerMobileNumber) {

        this.vehicleId = vehicleId;
        this.brand = brand;
        this.challanNumber = challanNumber;
        this.totalNoOfChallans = totalNoOfChallans;
        this.challanCategory = challanCategory;
        this.amount = amount;
        this.vehicleOwnerName = vehicleOwnerName;
        this.vehicleOwnerMobileNumber = vehicleOwnerMobileNumber;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public String getChallanNumber() {
        return challanNumber;
    }

    public int getTotalNoOfChallans() {
        return totalNoOfChallans;
    }

    public String getChallanCategory() {
        return challanCategory;
    }

    public double getAmount() {
        return amount;
    }

    public String getVehicleOwnerName() {
        return vehicleOwnerName;
    }

    public String getVehicleOwnerMobileNumber() {
        return vehicleOwnerMobileNumber;
    }
}


