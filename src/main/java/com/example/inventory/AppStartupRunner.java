package com.example.inventory;

import com.example.inventory.model.Product;
import com.example.inventory.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AppStartupRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(AppStartupRunner.class);
    private final ProductRepository productRepository;
    // private final ProductCustomDAO productCustomDAO;

    // Constructor Injection (Το Spring θα τα βάλει αυτόματα)
    public AppStartupRunner(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("--- Ξεκινάει το Seeding των δεδομένων στη MongoDB ---");

        // 1. Καθαρίζουμε τη βάση για να μην διπλογράφονται τα ίδια κάθε φορά που τρέχεις
        productRepository.deleteAll();

        // 2. Αποθήκευση δοκιμαστικών δεδομένων
        productRepository.save(new Product("Laptop", 1200.0, 10));
        productRepository.save(new Product("Mouse", 25.0, 50));
        productRepository.save(new Product("Keyboard", 45.0, 30));

        log.info("✅ Επιτυχής αποθήκευση 3 προϊόντων!");

        // 3. Εκτύπωση για επιβεβαίωση στο Console
        System.out.println("\n--- Προϊόντα στη MongoDB ---");
        productRepository.findAll().forEach(p ->
                System.out.println("ID: " + p.getId() + " | Όνομα: " + p.getName() + " | Τιμή: " + p.getPrice() + "€")
        );
    }
}