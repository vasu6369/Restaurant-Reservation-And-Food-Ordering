import enumaration.CusineType;
import enumaration.UserType;
import models.*;
import repository.DataStore;
import service.AuthService;
import ui.AdminUi;
import ui.CustomerUi;
import ui.RestaurantOwnerUi;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        printMsgWithProgressBar(90,30);
        AuthService authService=new AuthService();
        RestaurantOwnerUi restaurantOwnerUi=new RestaurantOwnerUi();
        AdminUi adminUi=new AdminUi();

        CustomerUi customerUi=new CustomerUi();
        loadSampleData();
        boolean flag=true;
        System.out.println("\n\n------------------------------------------------------------------------------------------");
        System.out.println("*================= WELCOME TO RESTAURANT RESERVATION AND FOOD ORDERING ==================*");
        System.out.println("------------------------------------------------------------------------------------------");
        while(flag){
            System.out.println("\n*============= HOME PAGE =============*");
            System.out.print("1.login\n2.signup\n3.Exit\nEnter Your Choice: ");
            int choice=input.nextInt();
            switch(choice){
                case 1:
                    User user=authService.login();
                    if(user!=null){
                        switch(user.getUserType()){
                            case UserType.RESTAURANT_OWNER:restaurantOwnerUi.restaurantOwnerUi((RestaurantOwner)user);break;
                            case UserType.CUSTOMER:customerUi.customerMenu((Customer)user);break;
                            case UserType.ADMIN:adminUi.adminMenu();break;
                        }
                    }
                    break;
                case 2:authService.signup();break;
                case 3:flag=false;break;
                default:System.out.println("-----Invalid Choice-----");
            }
        }
    }




    public static void loadSampleData() {
        Customer customer1 =new Customer("Vasu", "vasu@gmail.com", "123", 999999999);
        RestaurantOwner owner1 =new RestaurantOwner("Owner1", "owner@gmail.com", "123", 888888888);
        DataStore.users.put(customer1.getEmail(), customer1);
        DataStore.users.put(owner1.getEmail(), owner1);
        Resturant r1 = new Resturant("AMMAS", "Coimbatore", 100, 500, CusineType.INDIAN);
        Resturant r2 = new Resturant("PANJAVARNAM", "Chennai", 200, 800, CusineType.ITALIAN);
        DataStore.restaurants.put(r1.getRestaurantId(), r1);
        DataStore.restaurants.put(r2.getRestaurantId(), r2);
        DataStore.ownerRestaurantMapping.computeIfAbsent(owner1.getUserId(), k -> new ArrayList<>()).add(r1.getRestaurantId());
        DataStore.ownerRestaurantMapping.get(owner1.getUserId()).add(r2.getRestaurantId());
        addTable(r1, 2);
        addTable(r1, 4);
        addTable(r1, 6);
        addTable(r2, 2);
        addTable(r2, 4);
        addMenuItem(r1, "Dosa", 50);
        addMenuItem(r1, "Biryani", 150);
        addMenuItem(r1, "Meals", 120);
        addMenuItem(r2, "Pizza", 300);
        addMenuItem(r2, "Pasta", 250);
        addMenuItem(r2, "GarlicBread", 150);
        Admin admin = new Admin("Admin", "admin@gmail.com", "123", 777777777);
        DataStore.users.put(admin.getEmail(),admin);
    }
    private static void addTable(Resturant r, int capacity) {
        Table table = new Table(r.getRestaurantId(), capacity);
        DataStore.tables.put(table.getTableId(), table);
        DataStore.restaurantTableMapping.computeIfAbsent(r.getRestaurantId(), k -> new ArrayList<>()).add(table.getTableId());
    }
    private static void addMenuItem(Resturant r, String name, double price) {
        MenuItem item = new MenuItem(name, r.getRestaurantId(), price);
        DataStore.menuItems.put(item.getItemId(), item);
        DataStore.restaurntMenuMapping.computeIfAbsent(r.getRestaurantId(), k -> new ArrayList<>()).add(item.getItemId());
    }





    public static void printMsgWithProgressBar(int length, long timeInterval) {
        System.out.println("\n\nLoading Application.........");
        char incomplete = '░';
        char complete = '█';
        StringBuilder builder = new StringBuilder();
        Stream.generate(() -> incomplete).limit(length).forEach(builder::append);
        for(int i = 0; i<length; i++)
        {
            builder.setCharAt(i,complete);
            int percent=(i*100)/(length-1);
            String progressBar = "\r"+builder+"  "+percent+"%    ";
            System.out.print(progressBar);
            try
            {
                Thread.sleep(timeInterval);
            }
            catch (InterruptedException e)
            {
                System.out.println(e);
            }
        }
    }

}