package ui;

import service.AdminService;

import java.util.Scanner;

public class AdminUi {
    Scanner input=new Scanner(System.in);
    AdminService adminService=new AdminService();
    public void adminMenu(){
        boolean flag=true;
        while(flag){
            System.out.println("\n*================ ADMIN PAGE ================*");
            System.out.print("1.View User\n2.View Restaurant\n3.View Reservations\n4.View Feedback\n5.Exit\nEnter Your Choice: ");
            int choice=input.nextInt();
            switch(choice){
                case 1:adminService.viewAllUsers();break;
                case 2:adminService.viewAllRestaurants();break;
                case 3:adminService.viewAllReservations();break;
                case 4:adminService.viewFeedback();break;
                case 5:flag=false;break;
                default:System.out.println("-----Invalid Choice-----");
            }
        }
    }
}
