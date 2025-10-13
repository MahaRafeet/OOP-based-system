import java.util.ArrayList;
import java.util.Scanner;

public class FloralFrenchPerfumeService {
    static ArrayList<FloralFrenchPerfume> floralPerfumeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addNewFloralPerfume() {
        FloralFrenchPerfume perfume = new FloralFrenchPerfume();

        System.out.print("Enter Perfume ID: ");
        Integer id = Integer.parseInt(scanner.nextLine());
        while (id == null || id < 0 || checkIfIdExists(id)) {
            System.out.print("Invalid or existing ID. Enter again: ");
            id = Integer.parseInt(scanner.nextLine());
        }
        perfume.setId(id);

        System.out.print("Enter Dominant Flower: ");
        String dominantFlower = scanner.nextLine();
        while (dominantFlower == null || dominantFlower.isBlank()) {
            System.out.print("Invalid input. Enter Dominant Flower: ");
            dominantFlower = scanner.nextLine();
        }
        perfume.setDominantFlower(dominantFlower);

        System.out.print("Enter Olfactory Family: ");
        String olfactoryFamily = scanner.nextLine();
        while (olfactoryFamily == null || olfactoryFamily.isBlank()) {
            System.out.print("Invalid input. Enter Olfactory Family: ");
            olfactoryFamily = scanner.nextLine();
        }
        perfume.setOlfactoryFamily(olfactoryFamily);

        floralPerfumeList.add(perfume);
        System.out.println("Floral French perfume added successfully!");
    }

    public static void editFloralPerfume() {
        System.out.print("Enter the ID of the perfume to edit: ");
        Integer id = Integer.parseInt(scanner.nextLine());
        while (!checkIfIdExists(id)) {
            System.out.print("ID not found. Enter valid ID: ");
            id = Integer.parseInt(scanner.nextLine());
        }

        FloralFrenchPerfume perfumeToEdit = null;
        for (FloralFrenchPerfume perfume : floralPerfumeList) {
            if (perfume.getId().equals(id)) {
                perfumeToEdit = perfume;
                break;
            }
        }

        System.out.println("What do you want to edit?");
        System.out.println("1 - Dominant Flower");
        System.out.println("2 - Olfactory Family");

        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 1) {
            System.out.print("Enter new Dominant Flower: ");
            String newFlower = scanner.nextLine();
            perfumeToEdit.setDominantFlower(newFlower);
            System.out.println("Dominant Flower updated.");
        } else if (choice == 2) {
            System.out.print("Enter new Olfactory Family: ");
            String newFamily = scanner.nextLine();
            perfumeToEdit.setOlfactoryFamily(newFamily);
            System.out.println("Olfactory Family updated.");
        } else {
            System.out.println("Invalid choice.");
        }
    }

    public static void removeFloralPerfume() {
        System.out.print("Enter ID to remove: ");
        Integer id = Integer.parseInt(scanner.nextLine());

        FloralFrenchPerfume toRemove = null;
        for (FloralFrenchPerfume perfume : floralPerfumeList) {
            if (perfume.getId().equals(id)) {
                toRemove = perfume;
                break;
            }
        }

        if (toRemove != null) {
            floralPerfumeList.remove(toRemove);
            System.out.println("Perfume removed.");
        } else {
            System.out.println("Perfume with that ID not found.");
        }
    }

    public static void displayAllFloralPerfumes() {
        System.out.println("=== Floral French Perfumes ===");
        if (floralPerfumeList.isEmpty()) {
            System.out.println("No perfumes to display.");
        } else {
            for (FloralFrenchPerfume perfume : floralPerfumeList) {
                System.out.println("ID: " + perfume.getId());
                System.out.println("Dominant Flower: " + perfume.getDominantFlower());
                System.out.println("Olfactory Family: " + perfume.getOlfactoryFamily());
                System.out.println("-----------------------------");
            }
        }
    }

    public static boolean checkIfIdExists(int idToCheck) {
        for (FloralFrenchPerfume perfume : floralPerfumeList) {
            if (perfume.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}
