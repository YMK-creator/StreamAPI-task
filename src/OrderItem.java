enum Category {
    ELECTRONICS, CLOTHING, BOOKS, HOME, BEAUTY, TOYS
}

class OrderItem {
    private String productName;
    private int quantity;
    private double price;
    private Category category;

    public double getPrice() {
        return price;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }
}