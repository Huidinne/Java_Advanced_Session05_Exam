package service;

import exception.InvalidProductException;
import model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductService {
    private List<Product> products = new ArrayList<>();
    // CREATE
    public void addProduct(Product product) {
        boolean exists = products.stream()
                .anyMatch(p -> p.getId() == product.getId());
        if (exists) {
            throw new InvalidProductException("ID đã tồn tại!");
        }
        products.add(product);
    }
    // READ
    public void displayProducts() {
        System.out.printf("%-5s %-15s %-10s %-10s %-10s\n",
                "ID", "NAME", "PRICE", "QTY", "CATEGORY");
        products.forEach(p ->
                System.out.printf("%-5d %-15s %-10.2f %-10d %-10s\n",
                        p.getId(),
                        p.getName(),
                        p.getPrice(),
                        p.getQuantity(),
                        p.getCategory())
        );
    }
    // UPDATE
    public void updateQuantity(int id, int newQuantity) {
        Optional<Product> product = products.stream()
                .filter(p -> p.getId() == id)
                .findFirst();
        if (product.isPresent()) {
            product.get().setQuantity(newQuantity);
        } else {
            throw new InvalidProductException("Không tìm thấy sản phẩm!");
        }
    }
    // DELETE
    public void deleteOutOfStock() {
        products.removeIf(p -> p.getQuantity() == 0);
    }

}
