package service;

import enumaration.CusineType;
import models.Resturant;
import repository.DataStore;

import java.util.ArrayList;
import java.util.List;

public class RestaurantService implements IRestaurantservice{
    public List<Resturant> searchRestaurants(String location, CusineType cuisineType, double min, double max, double rating) {
        List<Resturant> result = new ArrayList<>();
        for (Resturant r : DataStore.restaurants.values()) {
            if (location != null && !r.getLocation().equalsIgnoreCase(location))
                continue;
            if (cuisineType != null && r.getCusineType()!=cuisineType)
                continue;
            if (r.getMinPricingRange()<min || r.getMinPricingRange()>max)
                continue;
            if (r.getRating()<rating)
                continue;
            result.add(r);
        }
        return result;
    }
}
