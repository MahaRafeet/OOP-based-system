import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class PerfumeDriver {

    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        displayMenu();
    }
    public static void displayMenu() {
        String choice = "";
        while (!choice.equals("q")) {
            System.out.println("===== Perfume Management Menu =====");
            System.out.println("1-Add a New Perfume");
            System.out.println("2-Edit an Existing Perfume");
            System.out.println("3-Remove a Perfume");
            System.out.println("4-Display All Perfumes");
            System.out.println("Enter (q)+(Enter) to Exit the menu ");
            System.out.println("==============================");
            System.out.print("Please enter your choice:");
            choice = scanner.nextLine();
            if (choice.equals("1")) {
                PerfumeService.addNewPerfume();
            } else if (choice.equals("2")) {
                PerfumeService.editPerfume();
            } else if (choice.equals("3")) {
                PerfumeService.removePerfume();
            } else if (choice.equals("4")) {
                PerfumeService.displayAllPerfume();
            } else if (!choice.equals("q")) {
                System.out.println("Invalid choice.Please Try Again");
            }

        }
        System.out.println("Exiting Perfume Manager Menu. Goodbye!");

    }
}