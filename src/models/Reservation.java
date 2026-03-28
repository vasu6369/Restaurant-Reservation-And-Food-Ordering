package models;

import enumaration.ReservationStatus;

import java.util.Date;

public class Reservation {
    private String reservationId;
    private Resturant restaurant;
    private Table table;
    private int guestCount;
    private User user;
    private Date startTime;
    private Date endTime;
    private ReservationStatus reservationStatus;
    private Bill bill;
    private Payment payment;
    private static Integer counter=0;

    public Reservation(Resturant restaurant, Table table, int guestCount, User user, Date startTime, Date endTime) {
        reservationId=(++counter).toString();
        this.restaurant = restaurant;
        this.table = table;
        this.guestCount = guestCount;
        this.user = user;
        this.startTime = startTime;
        this.endTime = endTime;
        reservationStatus=ReservationStatus.BOOKED;
    }

    public String getReservationId() {
        return reservationId;
    }

    public void setReservationId(String reservationId) {
        this.reservationId = reservationId;
    }

    public Resturant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Resturant restaurant) {
        this.restaurant = restaurant;
    }

    public Table getTable() {
        return table;
    }

    public void setTable(Table table) {
        this.table = table;
    }

    public int getGuestCount() {
        return guestCount;
    }

    public void setGuestCount(int guestCount) {
        this.guestCount = guestCount;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public ReservationStatus getReservationStatus() {
        return reservationStatus;
    }

    public void setReservationStatus(ReservationStatus reservationStatus) {
        this.reservationStatus = reservationStatus;
    }

    public Bill getBill() {
        return bill;
    }

    public void setBill(Bill bill) {
        this.bill = bill;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public void printReservation() {
        System.out.println("*======== RESERVATION ========*");
        System.out.println("ID        : " + reservationId);
        System.out.println("Customer  : " + user.getName());
        System.out.println("Restaurant: " + restaurant.getName());
        System.out.println("Table     : " + table.getTableId());
        System.out.println("Guests    : " + guestCount);
        System.out.println("Time      : " + startTime + " → " + endTime);
        System.out.println("Status    : " + reservationStatus);
        if (bill!=null) {
            printBill();
        }
        System.out.println("--------------------------------------\n");
    }

    private void printBill() {
        System.out.println("============ BILL DETAILS ============");
        for (BillItem item : bill.getItems()) {
            System.out.printf("%-25s : ₹%.2f\n", item.getDescription(), item.getAmount());
        }
        System.out.println("--------------------------------------");
        System.out.printf("%-25s : ₹%.2f\n", "Total Amount", bill.getTotalAmount());
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "reservationId='" + reservationId + '\'' +
                ", restaurantId=" + restaurant.getRestaurantId() +
                ", restaurantName=" + restaurant.getName() +
                ", tableId=" + table.getTableId() +
                ", guestCount=" + guestCount +
                ", user=" + user +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", reservationStatus=" + reservationStatus +
                ", Bill=" + bill +
                '}';
    }
}
