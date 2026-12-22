package com.campuslostfound.model;

import java.time.LocalDate;

public class Item {

    private String itemId;
    private String name;
    private String description;
    private String category;
    private String location;
    private LocalDate date;
    private ItemType type;
    private ItemStatus status;
    private String reporterId;

    public Item(String itemId, String name,String description, String category,String location, LocalDate date,ItemType type, String reporterId) {

        this.itemId = itemId;
        this.name = name;
        this.description = description;
        this.category = category;
        this.location = location;
        this.date = date;
        this.type = type;
        this.reporterId = reporterId;
        this.status = ItemStatus.ACTIVE;
    }

    public String getItemId() {
        return itemId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public String getLocation() {
        return location;
    }

    public LocalDate getDate() {
        return date;
    }

    public ItemType getType() {
        return type;
    }

    public ItemStatus getStatus() {
        return status;
    }

    public String getReporterId() {
        return reporterId;
    }

    public void setStatus(ItemStatus status) {
        this.status = status;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}