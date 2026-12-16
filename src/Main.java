import models.*;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("Welcome to your Wardrobe Manager");
        System.out.println("--------------------------------");

        Wardrobe mywardrobe = new Wardrobe();
        ClothingItem top = new TopWear(1, "Nike shirt", "M", "White", "Summer", "T-shirt");


        ClothingItem bottom = new BottomWear(
                2, "Jeans", "M",
                "Blue", "All Seasons", "Jeans"
        );

        ClothingItem shoes = new Shoes(
                3, "Nike Air Force", "39",
                "Black", "All Seasons", "Sneakers"
        );

        mywardrobe.addClothingItem(top);
        mywardrobe.addClothingItem(bottom);
        mywardrobe.addClothingItem(shoes);

        mywardrobe.viewWardrobe();
        


    }
}
