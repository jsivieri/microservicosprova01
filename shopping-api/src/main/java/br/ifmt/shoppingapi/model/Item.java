package br.ifmt.shoppingapi.model;

public class Item {
    private String productIdentifier;
    private Double price;

    public String getProductIdentifier() { return productIdentifier; }
    public void setProductIdentifier(String productIdentifier) { this.productIdentifier = productIdentifier; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
