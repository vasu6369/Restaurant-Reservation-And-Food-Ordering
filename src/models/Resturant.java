package models;

import enumaration.CusineType;

public class Resturant {
    private String restaurantId;
    private String name;
    private String location;
    private double minPricingRange;
    private double maxPricingRange;
    private CusineType cusineType;
    private boolean isAvailable;
    private double rating=0;
    private int totalrating=0;
    private static Integer counter=0;

    public Resturant(String name,String location,double minPricingRange,double maxPricingRange,CusineType cusineType){
        this.restaurantId=(++counter).toString();
        this.name = name;
        this.location = location;
        this.minPricingRange=minPricingRange;
        this.maxPricingRange=maxPricingRange;
        this.cusineType = cusineType;
        this.isAvailable = true;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }


    public CusineType getCusineType() {
        return cusineType;
    }

    public void setCusineType(CusineType cusineType) {
        this.cusineType = cusineType;
    }


    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public String getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(String restaurantId) {
        this.restaurantId = restaurantId;
    }

    public double getMinPricingRange() {
        return minPricingRange;
    }

    public void setMinPricingRange(double minPricingRange) {
        this.minPricingRange = minPricingRange;
    }

    public double getMaxPricingRange() {
        return maxPricingRange;
    }

    public void setMaxPricingRange(double maxPricingRange) {
        this.maxPricingRange = maxPricingRange;
    }

    public double getRating() {
        return rating;
    }

    public void updateRating(double newRating) {
        this.rating=((rating*totalrating)+newRating)/(++totalrating);
    }

    @Override
    public String toString() {
        return "Resturant{" +
                "restaurantId='" + restaurantId + '\'' +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", minPricingRange=" + minPricingRange +
                ", maxPricingRange=" + maxPricingRange +
                ", cusineType=" + cusineType +
                ", isAvailable=" + isAvailable +
                '}';
    }
}
