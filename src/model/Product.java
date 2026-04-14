package model;

public class Product {

    private int availableQuantity ;

    public  Product(int product){
        this.availableQuantity = product;

    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void reduceQuantity() {
        availableQuantity--;
    }
}
