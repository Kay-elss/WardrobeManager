

package models;

import java.io.*;
import java.util.ArrayList;

public class StorageManager {

    private static final String WARDROBE_FILE = "wardrobe.txt";
    private static final String OUTFITS_FILE = "outfits.txt";


    // SAVE CLOTHING ITEMS
    public static void saveWardrobe(Wardrobe wardrobe) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(WARDROBE_FILE))) {

            ArrayList<ClothingItem> clothes = wardrobe.getClothes();

            for (int i = 0; i < clothes.size(); i++) {

                ClothingItem item = clothes.get(i);

                String specificType = "";

                if (item instanceof TopWear) {
                    specificType = ((TopWear) item).getTopType();

                } else if (item instanceof BottomWear) {
                    specificType = ((BottomWear) item).getBottomType();

                } else if (item instanceof Shoes) {
                    specificType = ((Shoes) item).getShoeType();
                }

                String line = item.getId() + "|" +
                        item.getClass().getSimpleName() + "|" +
                        item.getName() + "|" +
                        item.getSize() + "|" +
                        item.getColor() + "|" +
                        item.getSeason() + "|" +
                        specificType;

                writer.write(line);
                writer.newLine();
            }

            System.out.println("Wardrobe saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving wardrobe: " + e.getMessage());
        }
    }


    // LOAD CLOTHING ITEMS
    public static void loadWardrobe(Wardrobe wardrobe) {

        File file = new File(WARDROBE_FILE);

        if (!file.exists()) {
            System.out.println("No saved wardrobe found.");
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 7) {
                        System.out.println("Skipping invalid clothing record.");
                        continue;
                    }

                    int id = Integer.parseInt(data[0]);

                    String itemType = data[1];
                    String name = data[2];
                    String size = data[3];
                    String color = data[4];
                    String season = data[5];
                    String specificType = data[6];

                    ClothingItem item = null;

                    switch (itemType) {

                        case "TopWear":
                            item = new TopWear(
                                    id, name, size, color, season, specificType
                            );
                            break;

                        case "BottomWear":
                            item = new BottomWear(
                                    id, name, size, color, season, specificType
                            );
                            break;

                        case "Shoes":
                            item = new Shoes(
                                    id, name, size, color, season, specificType
                            );
                            break;

                        default:
                            System.out.println("Unknown clothing type. Skipping record.");
                            continue;
                    }

                    wardrobe.addClothingItem(item);

                } catch (NumberFormatException e) {
                    System.out.println("Invalid clothing ID. Skipping record.");
                }
            }

            System.out.println("Wardrobe loading completed!");

        } catch (IOException e) {
            System.out.println("Error loading wardrobe: " + e.getMessage());
        }
    }


    // SAVE OUTFITS
    public static void saveOutfits(OutfitManager outfitManager) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(OUTFITS_FILE))) {

            ArrayList<Outfit> outfits = outfitManager.getOutfits();

            for (int i = 0; i < outfits.size(); i++) {

                Outfit outfit = outfits.get(i);

                StringBuilder itemIds = new StringBuilder();

                ArrayList<ClothingItem> items = outfit.getItems();

                for (int j = 0; j < items.size(); j++) {

                    itemIds.append(items.get(j).getId());

                    if (j < items.size() - 1) {
                        itemIds.append(",");
                    }
                }

                String line = outfit.getId() + "|" +
                        outfit.getName() + "|" +
                        itemIds;

                writer.write(line);
                writer.newLine();
            }

            System.out.println("Outfits saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving outfits: " + e.getMessage());
        }
    }


    // LOAD OUTFITS
    public static void loadOutfits(
            OutfitManager outfitManager,
            Wardrobe wardrobe) {

        File file = new File(OUTFITS_FILE);

        if (!file.exists()) {
            System.out.println("No saved outfits found.");
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 3 || data[2].isEmpty()) {
                        System.out.println("Skipping invalid outfit record.");
                        continue;
                    }

                    int outfitId = Integer.parseInt(data[0]);
                    String outfitName = data[1];

                    Outfit outfit = new Outfit(outfitId, outfitName);

                    String[] itemIds = data[2].split(",");

                    int addedItems = 0;

                    for (int i = 0; i < itemIds.length; i++) {

                        int clothingId = Integer.parseInt(itemIds[i]);

                        ClothingItem item =
                                wardrobe.findClothingItem(clothingId);

                        if (item != null) {
                            outfit.addItem(item);
                            addedItems++;
                        } else {
                            System.out.println(
                                    "Clothing item " + clothingId +
                                            " was not found for outfit " + outfitName
                            );
                        }
                    }

                    if (addedItems > 0) {
                        outfitManager.addOutfit(outfit);
                    } else {
                        System.out.println(
                                "Skipping outfit because it has no valid clothing items."
                        );
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Invalid outfit record. Skipping it.");
                }
            }

            System.out.println("Outfit loading completed!");

        } catch (IOException e) {
            System.out.println("Error loading outfits: " + e.getMessage());
        }
    }
}
