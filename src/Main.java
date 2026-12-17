import models.*;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("Welcome to your Wardrobe Manager");
        System.out.println("--------------------------------");

        // Create clothing objects
        ClothingItem top = new TopWear(
                1, "White Nike T-shirt", "M",
                "White", "Summer", "T-shirt"
        );

        ClothingItem bottom = new BottomWear(
                2, "Blue Jeans", "M",
                "Blue", "All Seasons", "Jeans"
        );

        ClothingItem shoes = new Shoes(
                3, "White Sneakers", "39",
                "White", "Summer", "Sneakers"
        );

        // Create an outfit
        Outfit summerOutfit = new Outfit(1, "Summer Casual");

        // Add clothing to outfit
        summerOutfit.addItem(top);
        summerOutfit.addItem(bottom);
        summerOutfit.addItem(shoes);

        // Display outfit
        System.out.println("\nMY OUTFIT");
        summerOutfit.displayOutfit();

        // Remove jeans
        System.out.println("\nREMOVING JEANS");
        summerOutfit.removeItem(2);

        // Display updated outfit
        System.out.println("\nUPDATED OUTFIT");
        summerOutfit.displayOutfit();
        


    }
}
