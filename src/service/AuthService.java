package service;

import models.Customer;
import models.RestaurantOwner;
import models.User;
import repository.DataStore;

import java.util.Scanner;

public class AuthService implements IAuthService{
    Scanner input = new Scanner(System.in);

    public User login() {
        System.out.print("Enter Your Email: ");
        String email = input.next();
        System.out.print("Enter Your Password: ");
        String password = input.next();
        User user=DataStore.users.get(email);
        System.out.print("\nAuthenticating");
        for(int i=0;i<7;i++){
            try{
                Thread.sleep(400);
                System.out.print(".");
            }catch (Exception e){
                System.out.println(e);
            }
        }
        if(user==null){
            System.out.println("\n*---- User Does Not Exist ----*");
            return null;
        }
        if(!user.getPassword().equals(password)){
            System.out.println("\n*---- Invalid Password ----*");
            return null;
        }
        System.out.println("\n*---- Login Success ----*");
        printWelcomeMessage(user);
        return user;
    }

    public void signup() {
        System.out.print("Enter Your Name: ");
        String name = input.next();
        System.out.print("Enter Your Email: ");
        String email = input.next();
        System.out.print("Enter Your Password: ");
        String password = input.next();
        System.out.print("Enter Your Phone Number: ");
        int pno=input.nextInt();
        System.out.println("Select User Type:");
        System.out.print("1. Customer\n2. Restaurant Owner\nEnter Choice: ");
        int choice = input.nextInt();
        User user = null;
        switch (choice) {
            case 1:
                user = new Customer(name, email, password, pno);
                break;
            case 2:
                user = new RestaurantOwner(name, email, password, pno);
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }
        DataStore.users.put(user.getEmail(),user);
        System.out.println("*---- Account Created Successfully ----*");
        System.out.println("*---- Login To Continue ----*");
    }



    private void printWelcomeMessage(User user) {
        System.out.println("*====================================*");
        switch (user.getUserType()) {
            case CUSTOMER:
                System.out.println("Welcome " + user.getName());
                System.out.println("Ready to explore delicious food?");
                break;
            case RESTAURANT_OWNER:
                System.out.println("Welcome " + user.getName());
                System.out.println("Manage your restaurant efficiently!");
                break;
            case ADMIN:
                System.out.println("Welcome Admin " + user.getName());
                System.out.println("System monitoring dashboard ready");
                break;
        }
        System.out.println("*====================================*");
    }


}
