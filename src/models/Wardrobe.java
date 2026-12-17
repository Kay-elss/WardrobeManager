package models;

import java.util.ArrayList;

//Stores ClothingItem objects
public class Wardrobe {
    private ArrayList<ClothingItem> clothes;

    public Wardrobe() {
        clothes = new ArrayList<>();
    }

    //gives access to the list
    public ArrayList<ClothingItem> getClothes() {
        return clothes;
    }

    public void addClothingItem(ClothingItem item){
        if (item == null){
            System.out.println("Cannot add an empty item");
            return;
        }
        if (findClothingItem(item.getId()) != null) {
            System.out.println("An item with this ID already exists!");
            return;
        }
        clothes.add(item);
        System.out.println("Clothing item added successfully");
    }

    public void viewWardrobe() {
        if (clothes.isEmpty()) {
            System.out.println("Your wardrobe is empty");
            return;
        }
        for (int i = 0; i < clothes.size(); i++) {
            clothes.get(i).displayDetails();
            System.out.println("----------------------");
        }
    }

    public ClothingItem findClothingItem(int id){
        for (int i = 0; i < clothes.size(); i++) {
            if(clothes.get(i).getId() == id) {
                return clothes.get(i);
            }
        }
        return null;
    }

    public void removeClothingItem(int id){
        ClothingItem item = findClothingItem(id);

        if (item != null) {
            clothes.remove(item);
            System.out.println("Item removed successfully!");
        }
        else{
            System.out.println("Item not found!");
        }
    }

    public void filterByCategory(String category){
        boolean found = false;

        for(int i = 0; i < clothes.size(); i++){
            if (clothes.get(i).getCategory().equalsIgnoreCase(category)){
                clothes.get(i).displayDetails();
                System.out.println("----------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No items found in this category");
        }
    }


    public void searchClothingByName(String searchName) {

        if (searchName == null || searchName.trim().isEmpty()) {
            System.out.println("Please enter a clothing name.");
            return;
        }

        boolean found = false;

        for (int i = 0; i < clothes.size(); i++) {

            ClothingItem item = clothes.get(i);

            if (item.getName().toLowerCase()
                    .contains(searchName.trim().toLowerCase())) {

                item.displayDetails();
                System.out.println("----------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching clothing items found.");
        }
    }


    public void updateClothingItem(int id, String name, String size, String color, String season){
        ClothingItem item = findClothingItem(id);

        if (item != null){
            item.setName(name);
            item.setSize(size);
            item.setColor(color);
            item.setSeason(season);

            System.out.println("Item updated successfully!");
        }
        else {
            System.out.println("Item not found!");
        }
    }

    //calculates the next clothing ID automatically
    public int getNextClothingId() {
        int highestId = 0;

        for (int i = 0; i < clothes.size(); i++) {
            if (clothes.get(i).getId() > highestId) {
                highestId = clothes.get(i).getId();
            }
        }

        return highestId + 1;
    }
}
