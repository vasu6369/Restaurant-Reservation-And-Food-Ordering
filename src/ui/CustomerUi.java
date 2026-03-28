package ui;

import enumaration.CusineType;
import enumaration.PaymentMode;
import enumaration.ReservationStatus;
import enumaration.TableStatus;
import models.*;
import repository.DataStore;
import service.LoyaltyService;
import service.PaymentService;
import service.RestaurantService;

import java.util.List;
import java.util.Scanner;

public class CustomerUi {
    Scanner input=new Scanner(System.in);
    RestaurantService restaurantService=new RestaurantService();
    PaymentService paymentService=new PaymentService();
    LoyaltyService loyaltyService = new LoyaltyService();

    public void customerMenu(Customer customer){
        boolean flag=true;
        while(flag){
            System.out.println("\n*================ CUSTOMER PAGE ================*");
            System.out.print("1.View Restaurants\n2.Reserve Table\n3.View My Reservation\n4.Cancel Reservation\n5.Search Restaurants\n6.Give Feedback\n7.View Loyalty Points\n8.Exit\nEnter Your Choice: ");
            int choice=input.nextInt();
            switch(choice){
                case 1:viewRestaurants();break;
                case 2:reserveTable(customer);break;
                case 3:viewMyReservations(customer);break;
                case 4:cancelReservation(customer);break;
                case 5:searchRestaurants();break;
                case 6:giveFeedback(customer);break;
                case 7:System.out.println("*---- Your Loyalty Points: "+customer.getLoyaltyPoints()+"   ----*");break;
                case 8:flag=false;break;
                default:System.out.println("-----Invalid Choice-----");
            }
        }
    }


    private void viewRestaurants(){
        if (DataStore.restaurants.isEmpty()) {
            System.out.println("No restaurants available.");
            return;
        }
        System.out.println("\n======== RESTAURANTS ========");
        for (var r : DataStore.restaurants.values()) {
            System.out.println("ID: " + r.getRestaurantId() + " | Name: " + r.getName() + " | Location: " + r.getLocation());
        }
    }


    public void reserveTable(Customer customer){
        viewRestaurants();
        System.out.print("Enter Restaurant ID: ");
        String rid = input.next();
        Resturant r = DataStore.restaurants.get(rid);
        if (r == null) {
            System.out.println("Invalid Restaurant");
            return;
        }
        System.out.print("Enter Number of Guests: ");
        int guests = input.nextInt();
        List<String> tableIds = DataStore.restaurantTableMapping.get(rid);
        if (tableIds == null || tableIds.isEmpty()) {
            System.out.println("No tables available.");
            return;
        }
        System.out.println("\n======== AVAILABLE TABLES ========");
        boolean found = false;
        for (String tid : tableIds) {
            Table t = DataStore.tables.get(tid);
            if (t.getCapacity() >= guests && t.getTableStatus() == TableStatus.AVAILABLE) {
                System.out.println("Table ID: " + t.getTableId() + " | Capacity: " + t.getCapacity());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No suitable tables available.");
            return;
        }
        System.out.print("Enter Table Id to Reserve: ");
        String selectedId = input.next();
        Table selectedTable = DataStore.tables.get(selectedId);
        if (selectedTable==null || selectedTable.getCapacity()<guests || selectedTable.getTableStatus()!=TableStatus.AVAILABLE || !selectedTable.getRestaurantId().equals(rid)) {
            System.out.println("Invalid Table Selection");
            return;
        }
        Reservation reservation = new Reservation(r,selectedTable,guests,customer,new java.util.Date(),new java.util.Date(System.currentTimeMillis()+3600000));

        Bill bill = new Bill();
        reservation.setBill(bill);
        bill.addItem("Table Charge ("+guests+" guests)",guests*30);

        DataStore.reservations.put(reservation.getReservationId(), reservation);
        DataStore.restaurantReservationMapping
                .computeIfAbsent(rid, k -> new java.util.ArrayList<>())
                .add(reservation.getReservationId());
        selectedTable.setTableStatus(TableStatus.RESERVED);
        customer.addToMyreservation(reservation);
        System.out.println("*---- Table Reserved Successfully ----*");
        loyaltyService.addReservationPoints(customer);
        askForPreOrder(r, reservation);

        printBill(bill);

        System.out.println("\n*---- Your Loyalty Points: " + customer.getLoyaltyPoints()+"  ----*");
        System.out.print("Do you want to redeem points? (y/n): ");
        char use = input.next().charAt(0);
        if (use == 'y') {
            double discount = loyaltyService.redeemPoints(customer);
            if (discount > 0) {
                bill.applyDiscount("Loyalty Discount", discount);
                System.out.println("Discount Applied: ₹" + discount);
            } else {
                System.out.println("Not enough points!");
            }
        }

        printBill(bill);

        PaymentMode mode = null;
        while (true) {
            System.out.println("Select Payment Mode:");
            System.out.print("1. UPI\n2. CARD\n3. WALLET\n4. CASH\nEnter Your Choice: ");
            int choice = input.nextInt();
            switch (choice) {
                case 1: mode = PaymentMode.UPI; break;
                case 2: mode = PaymentMode.CARD; break;
                case 3: mode = PaymentMode.WALLET; break;
                case 4: mode = PaymentMode.CASH; break;
                default:
                    System.out.println("*---- Invalid Payment Mode (Try Again) ----*");
                    continue;
            }
            break;
        }
        if (mode!=PaymentMode.CASH) {
            Payment payment = new Payment(bill.getTotalAmount(), mode);
            paymentService.processPayment(payment);
            payment.makeSucces();
            reservation.setPayment(payment);
            reservation.setReservationStatus(ReservationStatus.COMPLETED);
            loyaltyService.addPaymentPoints(customer,bill.getTotalAmount());
        } else {
            System.out.println("*---- Pay at Restaurant ----*");
            Payment payment = new Payment(bill.getTotalAmount(),mode);
            reservation.setReservationStatus(ReservationStatus.BOOKED);
        }
    }



    private void askForPreOrder(Resturant r, Reservation reservation){
        System.out.print("\nDo you want to pre-order food?(y/n): ");
        char ch=input.next().charAt(0);
        if (ch!='y') return;
        PreOrder preOrder=new PreOrder(reservation.getReservationId());
        var menuList=DataStore.restaurntMenuMapping.get(r.getRestaurantId());
        if (menuList==null || menuList.isEmpty()) {
            System.out.println("*---- No menu available ----*");
            return;
        }
        boolean flag = true;
        while (flag) {
            System.out.println("\n======== MENU ========");
            for (String id:menuList) {
                MenuItem item = DataStore.menuItems.get(id);
                System.out.println(item.getItemId()+" | "+item.getName()+" | ₹"+item.getPrice());
            }
            System.out.print("Enter Item ID: ");
            String itemId=input.next();
            MenuItem item=DataStore.menuItems.get(itemId);
            if (item == null) {
                System.out.println("Invalid Item");
                continue;
            }
            System.out.print("Enter Quantity: ");
            int qty=input.nextInt();
            preOrder.addItem(new PreOrderItem(item,qty));
            Bill bill=reservation.getBill();
            bill.addItem(item.getName()+" x"+qty,item.getPrice()*qty);
            System.out.print("Add more items? (y/n): ");
            if (input.next().charAt(0)!='y'){
                flag=false;
            }
        }
        DataStore.preOrders.put(preOrder.getPreOrderId(), preOrder);
        DataStore.reservationPreOrderMapping.put(reservation.getReservationId(), preOrder.getPreOrderId());
        System.out.println("*---- Pre-order placed successfully ----*");
    }



    private void viewMyReservations(Customer customer){
        List<Reservation> list=customer.getMyReservations();
        if(list.isEmpty()){
            System.out.println("*---- No reservations found ----*");
            return;
        }
        System.out.println("\n*---- My Reservations ----*");
        for(Reservation r:list){
            r.printReservation();
        }
    }


    private void cancelReservation(Customer customer){
        viewMyReservations(customer);
        System.out.print("Enter Reservation ID to cancel: ");
        String rid=input.next();
        Reservation res=DataStore.reservations.get(rid);
        if(res==null){
            System.out.println("Invalid ID");
            return;
        }
        if(res.getReservationStatus()== ReservationStatus.CANCELLED){
            System.out.println("*---- Already Cancelled ----*");
            return;
        }
        res.setReservationStatus(enumaration.ReservationStatus.CANCELLED);
        res.getTable().setTableStatus(TableStatus.AVAILABLE);
        System.out.println("*---- Reservation Cancelled ----*");
    }



    private void searchRestaurants(){
        input.nextLine();
        System.out.print("Enter Location (or press enter to skip): ");
        String location = input.nextLine();
        System.out.print("Enter Cuisine (1.INDIAN/2.CONTINENTAL/3.ITALIAN or 0 to skip): ");
        int ct=input.nextInt();
        CusineType cuisineType = null;
        if (ct!=0) {
            switch(ct){
                case 1: cuisineType = CusineType.INDIAN; break;
                case 2: cuisineType = CusineType.CONTINENTAL; break;
                case 3: cuisineType = CusineType.ITALIAN; break;
                default: System.out.println("Invalid cuisine, skipping filter");
            }
        }
        System.out.print("Enter Min Price (or -1): ");
        double min = input.nextDouble();
        System.out.print("Enter Max Price (or -1): ");
        double max = input.nextDouble();
        System.out.print("Enter Min Rating (0-5): ");
        double rating = input.nextDouble();
        List<Resturant> results = restaurantService.searchRestaurants(location.isEmpty()? null : location, cuisineType, min == -1 ? 0 : min, max == -1 ? Double.MAX_VALUE : max, rating);
        if (results.isEmpty()) {
            System.out.println("No restaurants found.");
            return;
        }
        System.out.println("===== SEARCH RESULTS =====");
        for (Resturant r : results) {
            System.out.println("ID: "+r.getRestaurantId()+" | Name: "+r.getName()+" | Location: "+r.getLocation()+" | Rating: "+r.getRating());
        }
    }


    private void giveFeedback(Customer customer) {
        viewRestaurants();
        System.out.print("Enter Restaurant ID: ");
        String rid=input.next();
        Resturant r=DataStore.restaurants.get(rid);
        if(r==null) {
            System.out.println("Invalid Restaurant");
            return;
        }
        System.out.print("Enter Rating (1-5): ");
        double rating=input.nextDouble();
        if (rating<1 || rating>5) {
            System.out.println("Invalid Rating");
            return;
        }
        input.nextLine();
        System.out.print("Enter Comment: ");
        String comment = input.nextLine();
        Feedback feedback = new Feedback(rid,customer.getUserId(), comment, rating);
        DataStore.feedbacks.put(feedback.getFeedbackId(), feedback);
        DataStore.restaurantFeedbackMapping.computeIfAbsent(rid, k -> new java.util.ArrayList<>()).add(feedback.getFeedbackId());
        r.updateRating(rating);
        System.out.println("*---- Feedback Submitted Successfully ----*");
        loyaltyService.addFeedbackPoints(customer);
    }

    private void printBill(Bill bill) {
        System.out.print("\nGenarating Bill");
        for(int i=0;i<5;i++){
            try{
                Thread.sleep(500);
                System.out.print(".");
            }catch (Exception e){
                System.out.println(e);
            }
        }
        System.out.println("\n=========== BILL DETAILS ============");
        for (BillItem item : bill.getItems()) {
            System.out.printf("%-25s : ₹%.2f\n", item.getDescription(), item.getAmount());
        }
        System.out.println("--------------------------------------");
        System.out.printf("%-25s : ₹%.2f\n", "Total Amount", bill.getTotalAmount());
        System.out.println("--------------------------------------");
    }
}
