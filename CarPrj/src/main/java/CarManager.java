/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import Com.*;
import java.util.ArrayList;

/**
 *
 * @author Admin
 */
public class CarManager {
    public static void main(String[] args) {
        // Create menu options
        ArrayList<String> ops = new ArrayList<>();
        ops.add("List all brands");
        ops.add("Add a new brand");
        ops.add("Search a brand based on its ID");
        ops.add("Update a brand");
        ops.add("Save brands to the file");
        ops.add("List all cars in ascending order of brand names");
        ops.add("List cars based on a part of an input brand name");
        ops.add("Add a car");
        ops.add("Remove a car based on its ID");
        ops.add("Update a car based on its ID");
        ops.add("Save cars to file");
        ops.add("Exit");
        
        // Initialize data
        BrandList brandList = new BrandList();
        brandList.loadFromFile("Brands.txt");
        
        CarList carList = new CarList(brandList);
        carList.loadFromFile("Cars.txt");
        
        // Main menu loop
        Menu menu = new Menu();
        int choice;
        
        System.out.println("=== MINH TRANG BMW CAR SHOWROOM ===");
        
        do {
            choice = menu.int_getChoice(ops);
            
            switch (choice) {
                case 1:
                    brandList.listBrands();
                    break;
                case 2:
                    brandList.addBrand();
                    break;
                case 3:
                    System.out.print("Enter Brand ID to search: ");
                    String searchID = Menu.sc.nextLine().trim();
                    int pos = brandList.searchID(searchID);
                    if (pos >= 0) {
                        System.out.println("Found: " + brandList.get(pos));
                    } else {
                        System.out.println("Not found!");
                    }
                    break;
                case 4:
                    brandList.updateBrand();
                    break;
                case 5:
                    brandList.saveToFile("Brands.txt");
                    break;
                case 6:
                    carList.listCars();
                    break;
                case 7:
                    carList.printBasedBrandName();
                    break;
                case 8:
                    carList.addCar();
                    break;
                case 9:
                    carList.removeCar();
                    break;
                case 10:
                    carList.updateCar();
                    break;
                case 11:
                    carList.saveToFile("Cars.txt");
                    break;
                case 12:
                    System.out.println("Thank you for using Minh Trang BMW Car Showroom!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
            
            if (choice != 12) {
                System.out.println("\nPress Enter to continue...");
                Menu.sc.nextLine();
            }
            
        } while (choice > 0 && choice <= ops.size() && choice != 12);
    }
}
