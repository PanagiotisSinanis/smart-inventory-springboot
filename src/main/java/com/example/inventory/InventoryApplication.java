package com.example.inventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

    @SpringBootApplication
    public class InventoryApplication {

        public static void main(String[] args) {
            // Αυτή η γραμμή ξεκινάει όλο το Spring Framework,
            // σηκώνει τον ενσωματωμένο Server (Tomcat)
            // και δημιουργεί το Application Context.
            SpringApplication.run(InventoryApplication.class, args);
        }
    }

