package ecommerceproductsystem;

public class Products implements Comparable<Products>{

    int productId;
    String productName;
    double price;
    String category;

    public Products(int productId, String productName, double price, String category) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.category = category;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

//    public double getPrice() {
//        return price;
//    }
//
//    public void setPrice(double price) {
//        this.price = price;
//    }

//    public String getCategory() {
//        return category;
//    }
//
//    public void setCategory(String category) {
//        this.category = category;
//    }



    @Override
    public String toString() {
        return "Products{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", price=" + price +
                ", category='" + category + '\'' +
                '}';
    }


    @Override
    public int compareTo(Products o) {
        return Double.compare(this.price, o.price);
    }

    public static void invalidPrice(double price){
        if(price<0){
            throw new InvalidPriceException("Prize should be positive");
        }
    }
}
