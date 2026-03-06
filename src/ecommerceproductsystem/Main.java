package ecommerceproductsystem;

import java.util.*;

import static ecommerceproductsystem.Products.invalidPrice;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Products> productsList = new ArrayList<>();
        Set<Products> productsSet = new HashSet<>();

        System.out.println("Enter number of products : ");
        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            try {
                System.out.println("Enter product ID : ");
                int productId = scanner.nextInt();

                System.out.println("Enter product name : ");
                String productName = scanner.next();

                System.out.println("Enter price : ");
                double price = scanner.nextDouble();
                invalidPrice(price);

                System.out.println("Enter category ; ");
                String category = scanner.next();

                Products products=new Products(productId,productName,price,category);

                productsList.add(products);
                productsSet.add(products);

            } catch (InvalidPriceException e) {
                System.out.println(e.getMessage());
            }
        }

//        productsList.forEach(System.out::println);
//        productsSet.forEach(System.out::println);

        System.out.println("\nProduct under thousand : ");
        productsList.stream().filter(products -> products.price < 1000).forEach(System.out::println);

        double totalPrice = productsList.stream().mapToDouble(products -> products.price).sum();
        System.out.println("\nTotal price : " + totalPrice);

        System.out.println("\nDistinct Category : ");
        productsList.stream().map(products -> products.category).distinct().forEach(System.out::println);

    }
}
