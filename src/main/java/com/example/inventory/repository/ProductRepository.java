package com.example.inventory.repository;

import com.example.inventory.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Λέει στο Spring ότι αυτό διαχειρίζεται τα δεδομένα
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Κληρονομεί έτοιμες μεθόδους όπως save(), findById(), delete() κτλ.
}