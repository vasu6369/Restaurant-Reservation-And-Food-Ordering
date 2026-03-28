package ui;

import enumaration.ReservationStatus;
import enumaration.TableStatus;
import models.*;
import repository.DataStore;

import java.util.List;
import java.util.Scanner;

public class RestaurantUi {
    Scanner input=new Scanner(System.in);
    public void restaurantPage(Resturant resturant){
        boolean flag=true;
        while(flag){
            System.out.println("\n*================ RESTAURANT "+resturant.getName()+" MENU ================*");
            System.out.print("1.Add MenuItem\n2.Add Table\n3.View Reservations\n4.Update MenuItem\n5.View MenuItems\n6.View Tables\n7.View FeedBack\n8.Update Reservation\n9.Exit\nEnter Your Choice: ");
            int choice=input.nextInt();
            switch(choice){
                case 1:addMenuItem(resturant);break;
                case 2:addTable(resturant);break;
                case 3:viewReservations(resturant);break;
                case 4:updateMenuItem(resturant);break;
                case 5:viewMenu(resturant);break;
                case 6:viewTables(resturant);break;
                case 7:viewFeedback(resturant);break;
                case 8:updateReservation(resturant);break;
                case 9:flag=false;break;
                default:System.out.println("-----Invalid Choice-----");
            }
        }
    }





    private void addMenuItem(Resturant resturant){
        boolean flag=true;
        do{
            System.out.print("Enter Item Name: ");
            String name=input.next();
            System.out.print("Price: ");
            double price=input.nextDouble();
            MenuItem menuitem=new MenuItem(name, resturant.getRestaurantId(), price);
            DataStore.menuItems.put(menuitem.getItemId(),menuitem);
            DataStore.restaurntMenuMapping.
                    computeIfAbsent(resturant.getRestaurantId(),k->new java.util.ArrayList<>())
                    .add(menuitem.getItemId());
            System.out.println("*---- Item Added Successfully ----*");
            System.out.print("Do you Need to Add More Item(y/n): ");
            char c=input.next().charAt(0);
            if(c!='y'){
                flag=false;
            }
        }while(flag);
    }


    private void addTable(Resturant resturant){
        boolean flag=true;
        do{
            System.out.print("Enter Table Capacity: ");
            int capacity=input.nextInt();
            Table table=new Table(resturant.getRestaurantId(),capacity);
            DataStore.tables.put(table.getTableId(),table);
            DataStore.restaurantTableMapping
                    .computeIfAbsent(resturant.getRestaurantId(), k -> new java.util.ArrayList<>())
                    .add(table.getTableId());
            System.out.println("*---- Table Added Successfully ----*");
            System.out.print("Do you Need to Add More Table(y/n): ");
            char c=input.next().charAt(0);
            if(c!='y'){
                flag=false;
            }
        }while(flag);
    }


    private void viewReservations(Resturant resturant) {
        List<String> list = DataStore.restaurantReservationMapping.get(resturant.getRestaurantId());
        if (list == null || list.isEmpty()) {
            System.out.println("*--- No reservations found ---*");
            return;
        }
        System.out.println("\n======== Reservations ========");
        for (String resId : list) {
            Reservation reservation = DataStore.reservations.get(resId);
            reservation.printReservation();
        }
    }


    public void viewTables(Resturant resturant){
        List<String> list=DataStore.restaurantTableMapping.get(resturant.getRestaurantId());
        if (list == null || list.isEmpty()) {
            System.out.println("*--- No tables found ---*");
            return;
        }
        System.out.println("\n======== TABLES ========");
        for (String id:list) {
            Table t=DataStore.tables.get(id);
            System.out.println("Table ID: " + id + " | Capacity: " + t.getCapacity() + " | Status: " + t.getTableStatus());
        }
    }


    private void viewMenu(Resturant resturant) {
        List<String> list = DataStore.restaurntMenuMapping.get(resturant.getRestaurantId());
        if (list == null || list.isEmpty()) {
            System.out.println("*--- No menu items found ---*");
            return;
        }
        System.out.println("\n======== MENU ITEMS ========");
        for (String itemId : list) {
            MenuItem item = DataStore.menuItems.get(itemId);
            System.out.println("ID: " + item.getItemId()+" | Name: "+item.getName()+" | Price: ₹" + item.getPrice());
        }
    }


    private void updateMenuItem(Resturant resturant) {
        List<String> list = DataStore.restaurntMenuMapping.get(resturant.getRestaurantId());
        if (list == null || list.isEmpty()) {
            System.out.println("No menu items to update.");
            return;
        }
        viewMenu(resturant);
        System.out.print("Enter Menu Item ID to update: ");
        String itemId=input.next();
        if (!DataStore.menuItems.containsKey(itemId)) {
            System.out.println("Invalid Item ID.");
            return;
        }
        MenuItem item = DataStore.menuItems.get(itemId);
        System.out.println("1. Update Name");
        System.out.println("2. Update Price");
        System.out.println("3. Update Both");
        System.out.print("Enter Your Choice: ");
        int choice = input.nextInt();
        switch (choice) {
            case 1:
                System.out.print("Enter New Name: ");
                item.setName(input.next());
                break;
            case 2:
                System.out.print("Enter New Price: ");
                item.setPrice(input.nextDouble());
                break;
            case 3:
                System.out.print("Enter New Name: ");
                item.setName(input.next());
                System.out.print("Enter New Price: ");
                item.setPrice(input.nextDouble());
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }
        System.out.println("*---- Menu Item Updated Successfully ----*");
    }

    public void updateReservation(Resturant resturant) {
        List<String> list = DataStore.restaurantReservationMapping.get(resturant.getRestaurantId());
        if (list == null || list.isEmpty()) {
            System.out.println("*--- No reservations found ---*");
            return;
        }

        viewReservations(resturant);

        System.out.print("Enter Reservation ID to update: ");
        String resId = input.next();
        Reservation reservation = DataStore.reservations.get(resId);
        if (reservation == null || !reservation.getRestaurant().getRestaurantId().equals(resturant.getRestaurantId())) {
            System.out.println("*--- Invalid Reservation ID ---*");
            return;
        }
        System.out.println("1.COMPLETE");
        System.out.println("2.CANCEL");
        System.out.print("Enter Status: ");
        int statusChoice = input.nextInt();
        switch (statusChoice) {
           case 1:
                reservation.setReservationStatus(ReservationStatus.COMPLETED);
                reservation.getTable().setTableStatus(TableStatus.AVAILABLE);
                break;
           case 2: reservation.setReservationStatus(ReservationStatus.CANCELLED);
                reservation.getTable().setTableStatus(TableStatus.AVAILABLE);
                break; default: System.out.println("Invalid status");
                return;
        }
        System.out.println("*---- Reservation Status Updated ----*");
    }


    private void viewFeedback(Resturant resturant) {
        List<String> list = DataStore.restaurantFeedbackMapping.get(resturant.getRestaurantId());
        if (list == null || list.isEmpty()) {
            System.out.println("*---- No Feedback Yet ----*");
            return;
        }
        System.out.println("\n======== CUSTOMER FEEDBACKS ========");
        for (String fid : list) {
            Feedback f = DataStore.feedbacks.get(fid);
            System.out.println("userId: "+f.getUserId()+" | Rating: "+f.getRating()+" | Comment: "+f.getComment());
        }
    }
}
