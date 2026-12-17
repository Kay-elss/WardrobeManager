import models.*;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Wardrobe wardrobe = new Wardrobe();
        OutfitManager outfitManager = new OutfitManager();

        // Load previously saved clothing
        StorageManager.loadWardrobe(wardrobe);

        // Load outfits after clothing has been loaded
        StorageManager.loadOutfits(outfitManager, wardrobe);


        int nextClothingId = wardrobe.getNextClothingId();
        int nextOutfitId = outfitManager.getNextOutfitId();

        boolean running = true;

        while (running) {
            System.out.println("  Welcome to your Wardrobe Manager ");
            System.out.println("************************************");
            System.out.println("1. Add clothing item");
            System.out.println("2. View wardrobe");
            System.out.println("3. Search clothing item");
            System.out.println("4. Update clothing item");
            System.out.println("5. Remove clothing item");
            System.out.println("6. Filter by category");
            System.out.println("7. Create outfit");
            System.out.println("8. View outfits");
            System.out.println("9. Update outfit name");
            System.out.println("10. Remove outfit");
            System.out.println("0. Exit");

            System.out.println("\nChoose an option: ");


            int choice = readInt(scanner);




            switch (choice) {
                case 0:
                    StorageManager.saveWardrobe(wardrobe);
                    StorageManager.saveOutfits(outfitManager);


                    running = false;
                    System.out.println("Goodbye!");
                    break;


                case 1:
                    System.out.print("How many clothing items would you like to add? ");
                    int numberOfItems = readInt(scanner);

                    if (numberOfItems <= 0) {
                        System.out.println("Please enter a number greater than 0.");
                        break;
                    }

                    for (int i = 1; i <= numberOfItems; i++) {

                        System.out.println("\nAdding clothing item " + i + " of " + numberOfItems);

                        int categoryChoice = 0;

                        while (categoryChoice < 1 || categoryChoice > 3) {
                            System.out.println("Choose clothing category:");
                            System.out.println("1. Top Wear");
                            System.out.println("2. Bottom Wear");
                            System.out.println("3. Shoes");

                            System.out.print("Enter category: ");
                            categoryChoice = readInt(scanner);

                            if (categoryChoice < 1 || categoryChoice > 3) {
                                System.out.println("Invalid category! Please choose 1, 2 or 3.");
                            }
                        }

                        System.out.print("Enter clothing name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter size: ");
                        String size = scanner.nextLine();

                        System.out.print("Enter colour: ");
                        String color = scanner.nextLine();

                        System.out.print("Enter season: ");
                        String season = scanner.nextLine();

                        System.out.print("Enter specific type (e.g. blouse, boots, shorts, sneakers): ");
                        String type = scanner.nextLine();

                        ClothingItem item = null;

                        if (categoryChoice == 1) {
                            item = new TopWear(nextClothingId, name, size, color, season, type);
                        } else if (categoryChoice == 2) {
                            item = new BottomWear(nextClothingId, name, size, color, season, type);
                        } else if (categoryChoice == 3) {
                            item = new Shoes(nextClothingId, name, size, color, season, type);
                        }

                        wardrobe.addClothingItem(item);
                        nextClothingId++;
                    }

                    StorageManager.saveWardrobe(wardrobe);
                    System.out.println("Finished adding clothing items!");
                    break;


                case 2:
                    wardrobe.viewWardrobe();
                    break;

                case 3:
                    System.out.println("\n--- SEARCH CLOTHING ITEM ---");

                    System.out.print("Enter clothing name to search: ");
                    String searchName = scanner.nextLine();

                    wardrobe.searchClothingByName(searchName);

                    break;

                case 4:
                    System.out.println("\n--- UPDATE CLOTHING ITEM ---");

                    wardrobe.viewWardrobe();

                    System.out.print("Enter clothing item ID to update: ");
                    int updateId = readInt(scanner);


                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();

                    System.out.print("Enter new size: ");
                    String newSize = scanner.nextLine();

                    System.out.print("Enter new colour: ");
                    String newColor = scanner.nextLine();

                    System.out.print("Enter new season: ");
                    String newSeason = scanner.nextLine();

                    wardrobe.updateClothingItem(
                            updateId, newName, newSize, newColor, newSeason
                    );
                    StorageManager.saveWardrobe(wardrobe);
                    break;

                case 5:
                    System.out.println("\n--- REMOVE CLOTHING ITEM ---");

                    wardrobe.viewWardrobe();

                    System.out.print("Enter clothing item ID to remove: ");
                    int removeId = readInt(scanner);

                    ClothingItem itemToRemove = wardrobe.findClothingItem(removeId);

                    if (itemToRemove == null) {
                        System.out.println("Item not found!");
                    } else {
                        int removedFromOutfits =
                                outfitManager.removeClothingItemFromOutfits(removeId);

                        wardrobe.removeClothingItem(removeId);

                        if (removedFromOutfits > 0) {
                            System.out.println(
                                    "The item was also removed from " +
                                            removedFromOutfits + " outfit(s)."
                            );
                        }

                        StorageManager.saveWardrobe(wardrobe);
                        StorageManager.saveOutfits(outfitManager);
                    }
                    break;

                case 6:
                    System.out.println("\n--- FILTER BY CATEGORY ---");

                    System.out.println("1. Top Wear");
                    System.out.println("2. Bottom Wear");
                    System.out.println("3. Shoes");

                    System.out.print("Choose category: ");
                    int filterChoice = readInt(scanner);


                    switch (filterChoice) {
                        case 1:
                            wardrobe.filterByCategory("Top");
                            break;

                        case 2:
                            wardrobe.filterByCategory("Bottom");
                            break;

                        case 3:
                            wardrobe.filterByCategory("Shoes");
                            break;

                        default:
                            System.out.println("Invalid category!");
                    }
                    break;

                case 7: {
                    System.out.println("\n--- CREATE OUTFIT ---");

                    wardrobe.viewWardrobe();

                    System.out.print("Enter outfit name: ");
                    String outfitName = scanner.nextLine();

                    System.out.print("How many clothing items do you want in this outfit? ");
                    numberOfItems = readInt(scanner);


                    if (numberOfItems <= 0) {
                        System.out.println("An outfit must contain at least one item.");
                        break;
                    }

                    Outfit newOutfit = new Outfit(nextOutfitId, outfitName);

                    int addedItems = 0;

                    for (int i = 0; i < numberOfItems; i++) {

                        System.out.print("Enter clothing item ID: ");
                        int itemId = readInt(scanner);


                        ClothingItem selectedItem = wardrobe.findClothingItem(itemId);

                        if (selectedItem != null) {
                            newOutfit.addItem(selectedItem);
                            addedItems++;
                        } else {
                            System.out.println("Clothing item not found. Skipping this item.");
                        }
                    }

                    if (addedItems > 0) {
                        outfitManager.addOutfit(newOutfit);
                        nextOutfitId++;

                        StorageManager.saveOutfits(outfitManager);
                    } else {
                        System.out.println("Outfit was not saved because no valid items were added.");
                    }

                    break;
                }
                case 8:
                    System.out.println("\n--- SAVED OUTFITS ---");
                    outfitManager.viewOutfits();
                    break;

                case 9: {
                    System.out.println("\n--- UPDATE OUTFIT NAME ---");

                    outfitManager.viewOutfits();

                    System.out.print("Enter outfit ID: ");
                    int outfitId = readInt(scanner);


                    System.out.print("Enter new outfit name: ");
                    String newOutfitName = scanner.nextLine();

                    outfitManager.updateOutfitName(outfitId, newOutfitName);
                    StorageManager.saveOutfits(outfitManager);
                    break;
                }

                case 10: {
                    System.out.println("\n--- REMOVE OUTFIT ---");

                    outfitManager.viewOutfits();

                    System.out.print("Enter outfit ID to remove: ");
                    int outfitId = readInt(scanner);


                    outfitManager.removeOutfit(outfitId);
                    StorageManager.saveOutfits(outfitManager);
                    break;
                }

                default:
                    System.out.println("Invalid option. Try again.");

            }
        }

        scanner.close();
    }

    private static int readInt(Scanner scanner) {

        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Please enter a number: ");
            scanner.next();
        }

        int number = scanner.nextInt();
        scanner.nextLine();

        return number;
    }
}
