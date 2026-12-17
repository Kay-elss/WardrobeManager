package models;

import java.util.ArrayList;

//Stores ClothingItem objects belonging to one outfit.
public class Outfit {
    private int id;
    private String name;
    private ArrayList<ClothingItem> items;

    public Outfit(int id, String name) {
        this.id = id;
        this.name = name;
        items = new ArrayList<>();
    }


    public void addItem(ClothingItem item) {

        if (item == null) {
            System.out.println("Cannot add an empty item!");
            return;
        }

        items.add(item);
        System.out.println("Item added to outfit successfully!");
    }

    public ArrayList<ClothingItem> getItems() {
        return items;
    }


    public void displayOutfit() {

        System.out.println("Outfit ID: " + id);
        System.out.println("Outfit Name: " + name);

        if (items.isEmpty()) {
            System.out.println("This outfit has no clothing items.");
            return;
        }

        for (int i = 0; i < items.size(); i++) {
            items.get(i).displayDetails();
            System.out.println("----------------------");
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public void removeItem(int itemId) {

        for (int i = 0; i < items.size(); i++) {

            if (items.get(i).getId() == itemId) {
                items.remove(i);
                System.out.println("Item removed from outfit successfully!");
                return;
            }
        }

        System.out.println("Item not found in this outfit!");
    }




}
