package ui;

import enumaration.CusineType;
import models.RestaurantOwner;
import models.Resturant;
import repository.DataStore;

import java.util.List;
import java.util.Scanner;

public class RestaurantOwnerUi {
    Scanner input=new Scanner(System.in);
    RestaurantUi restaurantUi=new RestaurantUi();
    public void restaurantOwnerUi(RestaurantOwner restaurantOwner){
        boolean flag=true;
        while(flag){
            System.out.println("\n*================ RESTAURANT OWNER MENU ================*");
            System.out.print("1.Add Restaurant\n2.View My Restaurant\n3.Select Restaurant\n4.Exit\nEnter Your Choice: ");
            int choice=input.nextInt();
            switch(choice){
                case 1:addRestaurant(restaurantOwner);break;
                case 2:viewRestaurant(restaurantOwner);break;
                case 3:selectRestaurant(restaurantOwner);break;
                case 4:flag=false;break;
                default:System.out.println("-----Invalid Choice-----");
            }
        }
    }





    private void addRestaurant(RestaurantOwner restaurantOwner) {
        System.out.print("Enter Restaurant Name: ");
        String name=input.next();
        System.out.println("Enter Restaurant Location: ");
        String location=input.next();
        System.out.print("Enter Minimum PriceRange: ");
        double minPricerange=input.nextDouble();
        System.out.print("Enter Maximun PriceRange: ");
        double maxPricerange=input.nextDouble();
        CusineType cusineType=CusineType.INDIAN;
        int ct;
        do{
            System.out.print("Enter Cusine Type (1.INDIAN/2.CONTINENTAL/3.ITALIAN): ");
            ct=input.nextInt();
            if(ct>=1 && ct<=3) break;
            System.out.println("*--- Invalid Choice Try Again ---*");
        }while(true);
        switch(ct){
            case 1:cusineType=CusineType.INDIAN;break;
            case 2:cusineType=CusineType.CONTINENTAL;break;
            case 3:cusineType=CusineType.ITALIAN;break;
        }
        Resturant restaurant=new Resturant(name,location,minPricerange,maxPricerange,cusineType);
        DataStore.restaurants.put(restaurant.getRestaurantId(),restaurant);
        DataStore.ownerRestaurantMapping.
                computeIfAbsent(restaurantOwner.getUserId(),k->new java.util.ArrayList<>())
                .add(restaurant.getRestaurantId());
        System.out.println("*---- Restaurant Added Successfully! ---*");
    }


    private void viewRestaurant(RestaurantOwner restaurantOwner) {
        List<String> restaurants=DataStore.ownerRestaurantMapping.get(restaurantOwner.getUserId());
        if(restaurants==null || restaurants.isEmpty()){
            System.out.println("*---- No Restaurants Added Yet ---*");
            return;
        }
        System.out.println("*---- My Restaurants ----*");
        for(String id:restaurants){
            Resturant resturant=DataStore.restaurants.get(id);
            System.out.println("Restaurant Id: "+resturant.getRestaurantId()+"  |  "+"Restaurant Name: "+resturant.getName());
        }
    }

    private void selectRestaurant(RestaurantOwner restaurantOwner){
        viewRestaurant(restaurantOwner);
        System.out.print("Enter Restaurant Id: ");
        String restaurantId=input.next();
        Resturant resturant=DataStore.restaurants.get(restaurantId);
        if(resturant==null){
            System.out.println("*---- Invalid Restaurant Id ---*");
            return;
        }
        restaurantUi.restaurantPage(resturant);
    }
}
