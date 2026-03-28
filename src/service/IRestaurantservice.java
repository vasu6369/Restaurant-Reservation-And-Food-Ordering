package service;

import enumaration.CusineType;
import models.Resturant;

import java.util.List;

public interface IRestaurantservice {
    List<Resturant> searchRestaurants(String location, CusineType cuisineType, double min, double max, double rating);
}
