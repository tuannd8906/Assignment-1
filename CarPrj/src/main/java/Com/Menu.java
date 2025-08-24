/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Com;

/**
 *
 * @author Admin
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    public static Scanner sc = new Scanner(System.in);
    
    public <E> int int_getChoice(ArrayList<E> options) {
        int response;
        int N = options.size();
        System.out.println("Choose an option:");
        for (int i = 0; i < N; i++) {
            System.out.println((i + 1) + ". " + options.get(i));
        }
        System.out.print("Please choose an option 1.." + N + ": ");
        response = sc.nextInt();
        sc.nextLine(); // consume newline
        return response;
    }
    
    public <E> E ref_getChoice(ArrayList<E> options) {
        int response;
        int N = options.size();
        do {
            response = int_getChoice(options);
            if (response < 1 || response > N) {
                System.out.println("Invalid choice! Please choose again.");
            }
        } while (response < 1 || response > N);
        return options.get(response - 1);
    }
}
