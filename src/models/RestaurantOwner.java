package models;

import enumaration.UserType;

public class RestaurantOwner extends User{
    public RestaurantOwner(String name, String email, String password, int phoneNo){
        super(name,email,password,phoneNo, UserType.RESTAURANT_OWNER);
    }
}
