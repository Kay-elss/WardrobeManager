import models.*;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("Welcome to your Wardrobe Manager");
        System.out.println("--------------------------------");


        OutfitManager manager = new OutfitManager();

        Outfit summer = new Outfit(1, "Summer Casual");
        Outfit winter = new Outfit(2, "Winter Style");

        manager.addOutfit(summer);
        manager.addOutfit(winter);

        System.out.println("\nALL OUTFITS");
        manager.viewOutfits();

        System.out.println("\nUPDATING OUTFIT");
        manager.updateOutfitName(1, "Summer Streetwear");

        manager.viewOutfits();

        System.out.println("\nREMOVING OUTFIT");
        manager.removeOutfit(2);

        manager.viewOutfits();
        


    }
}
