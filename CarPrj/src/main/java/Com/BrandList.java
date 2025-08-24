/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Com;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class BrandList extends ArrayList<Brand> {
    private Scanner sc = new Scanner(System.in);
    
    public BrandList() {
        super();
    }
    
    public boolean loadFromFile(String filename) {
        try {
            File f = new File(filename);
            if (!f.exists()) {
                System.out.println("File " + filename + " does not exist!");
                return false;
            }
            
            BufferedReader br = new BufferedReader(new FileReader(f));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(", ");
                if (parts.length >= 3) {
                    String brandID = parts[0];
                    String brandName = parts[1];
                    String[] soundPrice = parts[2].split(": ");
                    String soundBrand = soundPrice[0];
                    double price = Double.parseDouble(soundPrice[1]);
                    
                    Brand brand = new Brand(brandID, brandName, soundBrand, price);
                    this.add(brand);
                }
            }
            br.close();
            return true;
        } catch (Exception e) {
            System.out.println("Error loading file: " + e.getMessage());
            return false;
        }
    }
    
    public boolean saveToFile(String filename) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(filename));
            for (Brand brand : this) {
                bw.write(brand.toString());
                bw.newLine();
            }
            bw.close();
            System.out.println("Brands saved to file successfully!");
            return true;
        } catch (Exception e) {
            System.out.println("Error saving file: " + e.getMessage());
            return false;
        }
    }
    
    public int searchID(String brandID) {
        for (int i = 0; i < this.size(); i++) {
            if (this.get(i).getBrandID().equals(brandID)) {
                return i;
            }
        }
        return -1;
    }
    
    public Brand getUserChoice() {
        Menu menu = new Menu();
        return menu.ref_getChoice(this);
    }
    
    public void addBrand() {
        String brandID, brandName, soundBrand;
        double price;
        
        // Input Brand ID
        do {
            System.out.print("Enter Brand ID: ");
            brandID = sc.nextLine().trim();
            if (brandID.isEmpty()) {
                System.out.println("Brand ID cannot be blank!");
            } else if (searchID(brandID) >= 0) {
                System.out.println("Brand ID already exists!");
                brandID = "";
            }
        } while (brandID.isEmpty());
        
        // Input Brand Name
        do {
            System.out.print("Enter Brand Name: ");
            brandName = sc.nextLine().trim();
            if (brandName.isEmpty()) {
                System.out.println("Brand Name cannot be blank!");
            }
        } while (brandName.isEmpty());
        
        // Input Sound Brand
        do {
            System.out.print("Enter Sound Brand: ");
            soundBrand = sc.nextLine().trim();
            if (soundBrand.isEmpty()) {
                System.out.println("Sound Brand cannot be blank!");
            }
        } while (soundBrand.isEmpty());
        
        // Input Price
        do {
            System.out.print("Enter Price: ");
            try {
                price = Double.parseDouble(sc.nextLine());
                if (price <= 0) {
                    System.out.println("Price must be positive!");
                    price = -1;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid price format!");
                price = -1;
            }
        } while (price <= 0);
        
        Brand newBrand = new Brand(brandID, brandName, soundBrand, price);
        this.add(newBrand);
        System.out.println("Brand added successfully!");
    }
    
    public void updateBrand() {
        System.out.print("Enter Brand ID to update: ");
        String brandID = sc.nextLine().trim();
        
        int pos = searchID(brandID);
        if (pos < 0) {
            System.out.println("Not found!");
            return;
        }
        
        Brand brand = this.get(pos);
        String brandName, soundBrand;
        double price;
        
        // Input Brand Name
        do {
            System.out.print("Enter new Brand Name: ");
            brandName = sc.nextLine().trim();
            if (brandName.isEmpty()) {
                System.out.println("Brand Name cannot be blank!");
            }
        } while (brandName.isEmpty());
        
        // Input Sound Brand
        do {
            System.out.print("Enter new Sound Brand: ");
            soundBrand = sc.nextLine().trim();
            if (soundBrand.isEmpty()) {
                System.out.println("Sound Brand cannot be blank!");
            }
        } while (soundBrand.isEmpty());
        
        // Input Price
        do {
            System.out.print("Enter new Price: ");
            try {
                price = Double.parseDouble(sc.nextLine());
                if (price <= 0) {
                    System.out.println("Price must be positive!");
                    price = -1;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid price format!");
                price = -1;
            }
        } while (price <= 0);
        
        brand.setBrandName(brandName);
        brand.setSoundBrand(soundBrand);
        brand.setPrice(price);
        System.out.println("Brand updated successfully!");
    }
    
    public void listBrands() {
        if (this.isEmpty()) {
            System.out.println("No brands available!");
            return;
        }
        System.out.println("=== LIST OF BRANDS ===");
        for (int i = 0; i < this.size(); i++) {
            System.out.println((i + 1) + ". " + this.get(i));
        }
    }
}
