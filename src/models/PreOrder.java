package models;

import java.util.ArrayList;
import java.util.List;

public class PreOrder {
    private String preOrderId;
    private String reservationId;
    private List<PreOrderItem> items=new ArrayList<>();

    private static Integer counter=0;

    public PreOrder(String reservationId) {
        this.preOrderId = (++counter).toString();
        this.reservationId = reservationId;
    }

    public void addItem(PreOrderItem item) {
        items.add(item);
    }

    public List<PreOrderItem> getItems() {
        return items;
    }

    public String getPreOrderId() {
        return preOrderId;
    }

    public String getReservationId() {
        return reservationId;
    }

    public void setReservationId(String reservationId) {
        this.reservationId = reservationId;
    }

    public void setPreOrderId(String preOrderId) {
        this.preOrderId = preOrderId;
    }
}