package com.example.inventory;

import com.example.inventory.model.Product;
import com.example.inventory.repository.ProductRepository;
import com.example.inventory.repository.ProductCustomDAO; // Import το DAO μας
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class AppStartupRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(AppStartupRunner.class);
    private final ProductRepository productRepository;
    private final ProductCustomDAO productCustomDAO;

    public AppStartupRunner(ProductRepository productRepository, ProductCustomDAO productCustomDAO) {
        this.productRepository = productRepository;
        this.productCustomDAO = productCustomDAO;
    }

    @Override
    public void run(String... args) throws Exception {
        // 1. Seeding (όπως πριν)
        productRepository.save(new Product("Laptop", 1200.0, 10));
        productRepository.save(new Product("Mouse", 25.0, 50));
        productRepository.save(new Product("Keyboard", 45.0, 30));

        // 2. Έλεγχος για Command Line Arguments
        double minPrice = 0.0;
        if (args.length > 0) {
            try {
                minPrice = Double.parseDouble(args[0]);
                System.out.println("--- Φιλτράρισμα με βάση το Argument: > " + minPrice + " ---");
            } catch (NumberFormatException e) {
                System.out.println("Το argument δεν είναι αριθμός. Εμφάνιση όλων.");
            }
        }
        // 3. Χρήση του EntityManager (Custom DAO) για φιλτράρισμα
        List<Product> expensiveProducts = productCustomDAO.findProductsOverPrice(minPrice);

        System.out.println("Βρέθηκαν " + expensiveProducts.size() + " προϊόντα:");
        expensiveProducts.forEach(p ->
                System.out.println("- " + p.getName() + ": " + p.getPrice() + "€")
        );

        System.out.println("\n--- Εφαρμογή Έκπτωσης 10% (Dirty Checking) ---");
        productCustomDAO.applyGlobalDiscount(10.0);

        // Εκτύπωση για επιβεβαίωση
        productRepository.findAll().forEach(p ->
                System.out.println("Νέα τιμή για " + p.getName() + ": " + p.getPrice() + "€")
        );
    }
}


