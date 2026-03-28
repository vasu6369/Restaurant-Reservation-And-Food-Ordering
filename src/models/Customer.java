package models;

import enumaration.UserType;

import java.util.ArrayList;
import java.util.List;

public class Customer extends User{
   private List<Reservation> myReservations=new ArrayList<>();

    public Customer(String name, String email, String password, int phoneNo){
        super(name,email,password,phoneNo,UserType.CUSTOMER);
    }

    public List<Reservation> getMyReservations() {
        return myReservations;
    }

    public void setMyReservations(List<Reservation> myReservations) {
        this.myReservations = myReservations;
    }
    public void addToMyreservation(Reservation reservation){
        myReservations.add(reservation);
    }
}
