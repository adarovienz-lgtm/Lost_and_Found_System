/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lostandfoundsystem.models;

/**
 *
 * @author vienzadaro
 */
public class Item {
    private int itemId;
    private String itemName;
    private String status;
    private int categoryId;
    private int locationId;
    private int loggedBy;

    public Item() {}

    public Item(int itemId, String itemName, String status, int categoryId, int locationId, int loggedBy) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.status = status;
        this.categoryId = categoryId;
        this.locationId = locationId;
        this.loggedBy = loggedBy;
    }

    public Item(String itemName, String status, int categoryId, int locationId, int loggedBy) {
        this.itemName = itemName;
        this.status = status;
        this.categoryId = categoryId;
        this.locationId = locationId;
        this.loggedBy = loggedBy;
    }

    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    public int getLocationId() { return locationId; }
    public void setLocationId(int locationId) { this.locationId = locationId; }

    public int getLoggedBy() { return loggedBy; }
    public void setLoggedBy(int loggedBy) { this.loggedBy = loggedBy; }
}
