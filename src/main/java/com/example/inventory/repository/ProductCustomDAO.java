package com.example.inventory.repository;

import com.example.inventory.model.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Repository
public class ProductCustomDAO {

    // Inject τον EntityManager που διαχειρίζεται το Persistence Context
    @PersistenceContext
    private EntityManager entityManager;

    // Using Query Methods (JPQL)
    public List<Product> findProductsOverPrice(Double minPrice) {
        String jpql = "SELECT p FROM Product p WHERE p.price > :minPrice";
        TypedQuery<Product> query = entityManager.createQuery(jpql, Product.class);
        query.setParameter("minPrice", minPrice);
        return query.getResultList();
    }

    // Modifying Entities
    @Transactional // Απαραίτητο για αλλαγές στη βάση
    public void updateProductPrice(Long id, Double newPrice) {
        Product product = entityManager.find(Product.class, id);
        if (product != null) {
            product.setPrice(newPrice);
            // Εδώ δεν χρειάζεται .save(). Λόγω του @Transactional,
            // το JPA κάνει "Dirty Checking" και ενημερώνει τη βάση αυτόματα!
        }
    }

    @Transactional // Πολύ σημαντικό: Χωρίς αυτό το Dirty Checking δεν λειτουργεί!
    public void applyGlobalDiscount(double percentage) {
        // 1. Φέρνουμε όλα τα προϊόντα από τη βάση (γίνονται "Managed" από τον EntityManager)
        List<Product> products = entityManager.createQuery("SELECT p FROM Product p", Product.class).getResultList();

        for (Product product : products) {
            double newPrice = product.getPrice() * (1 - (percentage / 100));

            // 2. Απλά αλλάζουμε το property στο Java Object
            product.setPrice(newPrice);

            // Σημείωση: Το JPA "βλέπει" ότι το αντικείμενο άλλαξε.
            // Μόλις τελειώσει η μέθοδος (@Transactional), θα στείλει αυτόματα UPDATE SQL στη βάση!
        }
    }
}