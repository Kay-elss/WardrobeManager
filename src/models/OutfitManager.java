package models;

import java.util.ArrayList;
//Stores multiple Outfit objects
public class OutfitManager {
    private ArrayList<Outfit> outfits;

    public OutfitManager() {
        outfits = new ArrayList<>();
    }

    //Add a new outfit
    public void addOutfit(Outfit outfit){
        if (outfit == null){
            System.out.println("Cannot add an empty outfit!");
            return;
        }
        if (findOutfit(outfit.getId()) != null) {
            System.out.println("An outfit with this ID already exists!");
            return;
        }

        outfits.add(outfit);
        System.out.println("Outfit added successfully!");
    }

    //Display all saved outfits
    public void viewOutfits(){
        if(outfits.isEmpty()){
            System.out.println("You have no saved outfits.");
            return;
        }
        for (int i = 0; i < outfits.size(); i++) {
            outfits.get(i).displayOutfit();
            System.out.println("\n*********************");
        }

    }

    // Find an outfit using its ID
    public Outfit findOutfit(int id) {
        for (int i = 0; i < outfits.size(); i++) {
            if (outfits.get(i).getId() == id) {
                return outfits.get(i);
            }
        }

        return null;
    }

    // Remove an outfit
    public void removeOutfit(int id) {
        Outfit outfit = findOutfit(id);

        if (outfit != null) {
            outfits.remove(outfit);
            System.out.println("Outfit removed successfully!");
        } else {
            System.out.println("Outfit not found!");
        }
    }

    // Update an outfit's name
    public void updateOutfitName(int id, String newName) {
        Outfit outfit = findOutfit(id);

        if (outfit != null) {
            outfit.setName(newName);
            System.out.println("Outfit name updated successfully!");
        } else {
            System.out.println("Outfit not found!");
        }
    }

    // Allows StorageManager to access saved outfits
    public ArrayList<Outfit> getOutfits() {
        return outfits;
    }

    // Finds the next available outfit ID
    public int getNextOutfitId() {
        int highestId = 0;

        for (int i = 0; i < outfits.size(); i++) {
            if (outfits.get(i).getId() > highestId) {
                highestId = outfits.get(i).getId();
            }
        }

        return highestId + 1;
    }

    public int removeClothingItemFromOutfits(int itemId) {
        int removedCount = 0;

        for (int i = 0; i < outfits.size(); i++) {
            boolean removed = outfits.get(i).removeItem(itemId);

            if (removed) {
                removedCount++;
            }
        }

        return removedCount;
    }
}
