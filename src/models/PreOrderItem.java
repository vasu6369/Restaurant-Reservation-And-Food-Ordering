package models;

public class PreOrderItem {

    private MenuItem menuItem;
    private int quantity;

    public PreOrderItem(MenuItem menuItemId,int quantity) {
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    public MenuItem getMenuItemId() {
        return menuItem;
    }

    public int getQuantity() {
        return quantity;
    }
}