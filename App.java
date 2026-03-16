package com.example.hibernatecrud;

import com.example.hibernatecrud.dao.ProductDao;
import com.example.hibernatecrud.model.Product;
import com.example.hibernatecrud.util.HibernateUtil;

import java.util.List;
import java.util.Optional;

/**
 * Demonstrates basic CRUD operations using Hibernate + JPA.
 */
public class App {
    public static void main(String[] args) {
        ProductDao dao = new ProductDao();

        // 1) Insert multiple products
        Product p1 = new Product("Wireless Mouse", "Ergonomic wireless mouse", 23.99, 120);
        Product p2 = new Product("Mechanical Keyboard", "RGB backlit mechanical keyboard", 89.50, 80);
        Product p3 = new Product("USB-C Hub", "7-in-1 USB-C hub with HDMI", 49.95, 35);

        dao.save(p1);
        dao.save(p2);
        dao.save(p3);

        System.out.println("--- Created products ---");
        printAll(dao);

        // 2) Retrieve a product by id
        System.out.println("--- Retrieve product by id ---");
        Optional<Product> maybeProduct = dao.findById(p2.getId());
        maybeProduct.ifPresentOrElse(
                product -> System.out.println("Found: " + product),
                () -> System.out.println("Product not found")
        );

        // 3) Update price and quantity
        System.out.println("--- Update product price and quantity ---");
        boolean updatedPrice = dao.updatePrice(p1.getId(), 21.99);
        boolean updatedQuantity = dao.updateQuantity(p1.getId(), 140);
        System.out.println("Updated price: " + updatedPrice + ", Updated quantity: " + updatedQuantity);
        printAll(dao);

        // 4) Delete discontinued product
        System.out.println("--- Delete discontinued product ---");
        boolean deleted = dao.deleteById(p3.getId());
        System.out.println("Deleted product id " + p3.getId() + ": " + deleted);
        printAll(dao);

        HibernateUtil.shutdown();
    }

    private static void printAll(ProductDao dao) {
        List<Product> products = dao.findAll();
        products.forEach(System.out::println);
    }
}
