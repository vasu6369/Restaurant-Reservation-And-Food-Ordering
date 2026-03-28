package models;

import enumaration.TableStatus;

public class Table {
    private String tableId;
    private String restaurantId;
    private int capacity;
    private TableStatus tableStatus;
    private static Integer counter=0;

    public Table(String restaurantId,int capacity) {
        this.tableId=(++counter).toString();
        this.restaurantId=restaurantId;
        this.capacity = capacity;
        this.tableStatus = TableStatus.AVAILABLE;
    }

    public String getTableId() {
        return tableId;
    }

    public void setTableId(String tableId) {
        this.tableId = tableId;
    }


    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public TableStatus getTableStatus() {
        return tableStatus;
    }

    public void setTableStatus(TableStatus tableStatus) {
        this.tableStatus = tableStatus;
    }


    public String getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(String restaurantId) {
        this.restaurantId = restaurantId;
    }

    @Override
    public String toString() {
        return "Table{" +
                "tableId='" + tableId + '\'' +
                ", capacity=" + capacity +
                ",restaurantId="+restaurantId+
                ", tableStatus=" + tableStatus +
                '}';
    }
}
