package com.example.inventory.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service // 1. Ορίζει την κλάση ως Managed Bean στο Application Context
@Scope("singleton") // 2. Ορίζει ότι θα υπάρχει μόνο ΕΝΑ instance σε όλη την εφαρμογή (Default)
public class InventoryService {

    // 3. Χρήση @Value για να "τραβήξουμε" τιμές από το application.yml
    @Value("${app.welcome-message}")
    private String welcomeMsg;

    @Value("${app.description}")
    private String appDesc;

    // Ένας Constructor (θα τον χρειαστούμε μετά για το Repository)
    public InventoryService() {
        System.out.println("InventoryService: Δημιουργήθηκε το Bean!");
    }

    // 4. Μια μέθοδος που χρησιμοποιεί τις τιμές
    public String getSystemInfo() {
        return appDesc + " -> " + welcomeMsg;
    }

    @PostConstruct // Εκτελείται αυτόματα μόλις ετοιμαστεί το Bean
    public void init() {
        System.out.println("InventoryService έτοιμο με μήνυμα: " + welcomeMsg);
    }
}