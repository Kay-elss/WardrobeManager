import models.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Wardrobe wardrobe = new Wardrobe();
        OutfitManager outfitManager = new OutfitManager();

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

            int choice = scanner.nextInt();

            switch (choice) {
                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                case 1:
                    System.out.println("Add item selected");
                    break;

                case 2:
                    System.out.println("View wardrobe");
                    break;

                case 3:
                    System.out.println("Search item selected");
                    break;

                case 4:
                    System.out.println("Update item selected");
                    break;

                case 5:
                    System.out.println("Remove item selected");
                    break;

                case 6:
                    System.out.println("Filter clothing item selected");
                    break;

                case 7:
                    System.out.println("Create outfit selected");
                    break;

                case 8:
                    System.out.println("View outfits");
                    break;

                case 9:
                    System.out.println("Update outfit name selected");
                    break;

                case 10:
                    System.out.println("Remove outfit selected");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");


            }

        }



        scanner.close();




        


    }
}
