package br.ifmt.shoppingapi.model;

import java.util.Date;
import java.util.List;

public class Shop {
    private String id;
    private String userIdentifier;
    private Date date;
    private List<Item> items;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getUserIdentifier() { return userIdentifier; }
    public void setUserIdentifier(String userIdentifier) { this.userIdentifier = userIdentifier; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    public List<Item> getItems() { return items; }
    public void setItems(List<Item> items) { this.items = items; }
}
