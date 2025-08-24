/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Com;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.regex.Pattern;

/**
 *
 * @author Admin
 */
public class CarList extends ArrayList<Car> {
    private BrandList brandList;
    private Scanner sc = new Scanner(System.in);
    private Pattern framePattern = Pattern.compile("F\\d{5}");
    private Pattern enginePattern = Pattern.compile("E\\d{5}");
    
    public CarList(BrandList brandList) {
        super();
        this.brandList = brandList;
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
                if (parts.length >= 5) {
                    String carID = parts[0];
                    String brandID = parts[1];
                    String color = parts[2];
                    String frameID = parts[3];
                    String engineID = parts[4];
                    
                    int pos = brandList.searchID(brandID);
                    if (pos >= 0) {
                        Brand brand = brandList.get(pos);
                        Car car = new Car(carID, brand, color, frameID, engineID);
                        this.add(car);
                    }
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
            for (Car car : this) {
                bw.write(car.toString());
                bw.newLine();
            }
            bw.close();
            System.out.println("Cars saved to file successfully!");
            return true;
        } catch (Exception e) {
            System.out.println("Error saving file: " + e.getMessage());
            return false;
        }
    }
    
    public int searchID(String carID) {
        for (int i = 0; i < this.size(); i++) {
            if (this.get(i).getCarID().equals(carID)) {
                return i;
            }
        }
        return -1;
    }
    
    public int searchFrame(String frameID) {
        for (int i = 0; i < this.size(); i++) {
            if (this.get(i).getFrameID().equals(frameID)) {
                return i;
            }
        }
        return -1;
    }
    
    public int searchEngine(String engineID) {
        for (int i = 0; i < this.size(); i++) {
            if (this.get(i).getEngineID().equals(engineID)) {
                return i;
            }
        }
        return -1;
    }
    
    public void addCar() {
        String carID, color, frameID, engineID;
        
        // Input Car ID
        do {
            System.out.print("Enter Car ID: ");
            carID = sc.nextLine().trim();
            if (carID.isEmpty()) {
                System.out.println("Car ID cannot be blank!");
            } else if (searchID(carID) >= 0) {
                System.out.println("Car ID already exists!");
                carID = "";
            }
        } while (carID.isEmpty());
        
        // Choose Brand
        System.out.println("Choose a brand:");
        Brand brand = brandList.getUserChoice();
        
        // Input Color
        do {
            System.out.print("Enter Color: ");
            color = sc.nextLine().trim();
            if (color.isEmpty()) {
                System.out.println("Color cannot be blank!");
            }
        } while (color.isEmpty());
        
        // Input Frame ID
        do {
            System.out.print("Enter Frame ID (F00000 format): ");
            frameID = sc.nextLine().trim();
            if (!framePattern.matcher(frameID).matches()) {
                System.out.println("Frame ID must be in F00000 format!");
                frameID = "";
            } else if (searchFrame(frameID) >= 0) {
                System.out.println("Frame ID already exists!");
                frameID = "";
            }
        } while (frameID.isEmpty());
        
        // Input Engine ID
        do {
            System.out.print("Enter Engine ID (E00000 format): ");
            engineID = sc.nextLine().trim();
            if (!enginePattern.matcher(engineID).matches()) {
                System.out.println("Engine ID must be in E00000 format!");
                engineID = "";
            } else if (searchEngine(engineID) >= 0) {
                System.out.println("Engine ID already exists!");
                engineID = "";
            }
        } while (engineID.isEmpty());
        
        Car newCar = new Car(carID, brand, color, frameID, engineID);
        this.add(newCar);
        System.out.println("Car added successfully!");
    }
    
    public void printBasedBrandName() {
        System.out.print("Enter a part of brand name: ");
        String partOfBrandName = sc.nextLine().trim();
        
        int count = 0;
        System.out.println("=== SEARCH RESULTS ===");
        for (Car car : this) {
            if (car.getBrand().getBrandName().contains(partOfBrandName)) {
                System.out.println(car.screenString());
                System.out.println("---");
                count++;
            }
        }
        
        if (count == 0) {
            System.out.println("No result!");
        }
    }
    
    public boolean removeCar() {
        System.out.print("Enter Car ID to remove: ");
        String removedID = sc.nextLine().trim();
        
        int pos = searchID(removedID);
        if (pos < 0) {
            System.out.println("Not found!");
            return false;
        }
        
        this.remove(pos);
        System.out.println("Car removed successfully!");
        return true;
    }
    
    public boolean updateCar() {
        System.out.print("Enter Car ID to update: ");
        String updatedID = sc.nextLine().trim();
        
        int pos = searchID(updatedID);
        if (pos < 0) {
            System.out.println("Not found!");
            return false;
        }
        
        Car car = this.get(pos);
        String color, frameID, engineID;
        
        // Choose Brand
        System.out.println("Choose a new brand:");
        Brand brand = brandList.getUserChoice();
        
        // Input Color
        do {
            System.out.print("Enter new Color: ");
            color = sc.nextLine().trim();
            if (color.isEmpty()) {
                System.out.println("Color cannot be blank!");
            }
        } while (color.isEmpty());
        
        // Input Frame ID
        do {
            System.out.print("Enter new Frame ID (F00000 format): ");
            frameID = sc.nextLine().trim();
            if (!framePattern.matcher(frameID).matches()) {
                System.out.println("Frame ID must be in F00000 format!");
                frameID = "";
            } else if (searchFrame(frameID) >= 0 && !frameID.equals(car.getFrameID())) {
                System.out.println("Frame ID already exists!");
                frameID = "";
            }
        } while (frameID.isEmpty());
        
        // Input Engine ID
        do {
            System.out.print("Enter new Engine ID (E00000 format): ");
            engineID = sc.nextLine().trim();
            if (!enginePattern.matcher(engineID).matches()) {
                System.out.println("Engine ID must be in E00000 format!");
                engineID = "";
            } else if (searchEngine(engineID) >= 0 && !engineID.equals(car.getEngineID())) {
                System.out.println("Engine ID already exists!");
                engineID = "";
            }
        } while (engineID.isEmpty());
        
        car.setBrand(brand);
        car.setColor(color);
        car.setFrameID(frameID);
        car.setEngineID(engineID);
        System.out.println("Car updated successfully!");
        return true;
    }
    
    public void listCars() {
        if (this.isEmpty()) {
            System.out.println("No cars available!");
            return;
        }
        
        Collections.sort(this);
        System.out.println("=== LIST OF CARS (Sorted by Brand Name) ===");
        for (Car car : this) {
            System.out.println(car.screenString());
            System.out.println("---");
        }
    }
}
