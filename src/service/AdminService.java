package service;

import models.Feedback;
import models.Reservation;
import models.Resturant;
import models.User;
import repository.DataStore;

public class AdminService implements IAdminService{

    public void viewAllUsers() {
        System.out.println("\n======== USERS ========");
        for (User u : DataStore.users.values()) {
            System.out.println(u);
        }
    }

    public void viewAllRestaurants() {
        System.out.println("\n======== RESTAURANTS ========");
        for (Resturant r : DataStore.restaurants.values()) {
            System.out.println(r);
        }
    }

    public void viewAllReservations() {
        System.out.println("\n======== RESERVATIONS ========");
        for (Reservation r : DataStore.reservations.values()) {
            r.printReservation();
        }
    }

    public void viewFeedback() {
        System.out.println("\n======== FEEDBACK ========");
        for (Feedback f : DataStore.feedbacks.values()) {
            System.out.println("Restaurant ID: "+f.getRestaurantId()+" | Rating: "+f.getRating()+" | Comment: "+f.getComment());
        }
    }
}
