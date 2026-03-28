package repository;

import models.*;

import java.util.HashMap;
import java.util.List;

public class DataStore {
    public static HashMap<String,User> users=new HashMap<>();
    public static HashMap<String,Resturant> restaurants=new HashMap<>();
    public static HashMap<String,MenuItem> menuItems=new HashMap<>();
    public static HashMap<String, Table> tables = new HashMap<>();
    public static HashMap<String, Reservation> reservations = new HashMap<>();
    public static HashMap<String,PreOrder> preOrders = new HashMap<>();
    public static HashMap<String, Feedback> feedbacks = new HashMap<>();


    public static HashMap<String,List<String>> ownerRestaurantMapping=new HashMap<>();
    public static HashMap<String,List<String>> restaurntMenuMapping=new HashMap<>();
    public static HashMap<String,List<String>> restaurantTableMapping = new HashMap<>();
    public static HashMap<String,List<String>> restaurantReservationMapping = new HashMap<>();
    public static HashMap<String,String> reservationPreOrderMapping = new HashMap<>();
    public static HashMap<String, List<String>> restaurantFeedbackMapping = new HashMap<>();
}
