import java.util.ArrayList;
import java.util.Scanner;

public class MuskBasedArabicPerfumeService {
    static ArrayList<MuskBasedArabicPerfume> perfumeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addNewPerfume() {
        String continueAdding = "yes";

        while (continueAdding.equals("yes")) {
            MuskBasedArabicPerfume perfume = new MuskBasedArabicPerfume();

            // ID
            System.out.print("Enter the perfume ID: ");
            Integer id = Integer.parseInt(scanner.nextLine());
            while (id == null || id < 0 || checkIfIdExists(id)) {
                System.out.print("Invalid or existing ID. Enter a new perfume ID: ");
                id = Integer.parseInt(scanner.nextLine());
            }
            perfume.setId(id);

            // Musk Type
            System.out.print("Enter Musk Type (e.g., white musk): ");
            String muskType = scanner.nextLine();
            while (muskType == null || muskType.isBlank()) {
                System.out.print("Invalid input. Enter Musk Type again: ");
                muskType = scanner.nextLine();
            }
            perfume.setMuskType(muskType);

            // Animalic Notes
            System.out.print("Enter Animalic Notes (e.g., intense, deep): ");
            String animalic = scanner.nextLine();
            while (animalic == null || animalic.isBlank()) {
                System.out.print("Invalid input. Enter Animalic Notes again: ");
                animalic = scanner.nextLine();
            }
            perfume.setAnimalicNotes(animalic);

            perfumeList.add(perfume);
            System.out.println("Musk Based Arabic Perfume added successfully!");

            System.out.print("Do you want to add more perfumes? (yes/No): ");
            continueAdding = scanner.nextLine().toLowerCase();
        }
    }

    public static void editPerfume() {
        System.out.print("Enter the perfume ID to edit: ");
        int idToEdit = Integer.parseInt(scanner.nextLine());
        while (!checkIfIdExists(idToEdit)) {
            System.out.print("ID not found. Enter a valid perfume ID: ");
            idToEdit = Integer.parseInt(scanner.nextLine());
        }

        MuskBasedArabicPerfume perfumeToEdit = null;
        for (MuskBasedArabicPerfume perfume : perfumeList) {
            if (perfume.getId() == idToEdit) {
                perfumeToEdit = perfume;
                break;
            }
        }

        if (perfumeToEdit == null) {
            System.out.println("Unexpected error: perfume not found.");
            return;
        }

        System.out.println("What would you like to edit?");
        System.out.println("1 - Musk Type");
        System.out.println("2 - Animalic Notes");
        System.out.print("Enter your choice: ");
        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 1) {
            System.out.print("Enter new Musk Type: ");
            String newMusk = scanner.nextLine();
            while (newMusk == null || newMusk.isBlank()) {
                System.out.print("Invalid input. Enter Musk Type again: ");
                newMusk = scanner.nextLine();
            }
            perfumeToEdit.setMuskType(newMusk);
            System.out.println("Musk Type updated.");
        } else if (choice == 2) {
            System.out.print("Enter new Animalic Notes: ");
            String newAnimalic = scanner.nextLine();
            while (newAnimalic == null || newAnimalic.isBlank()) {
                System.out.print("Invalid input. Enter Animalic Notes again: ");
                newAnimalic = scanner.nextLine();
            }
            perfumeToEdit.setAnimalicNotes(newAnimalic);
            System.out.println("Animalic Notes updated.");
        } else {
            System.out.println("Invalid choice.");
        }
    }

    public static void removePerfume() {
        System.out.print("Enter the perfume ID to remove: ");
        int idToRemove = Integer.parseInt(scanner.nextLine());
        while (!checkIfIdExists(idToRemove)) {
            System.out.print("Invalid ID. Enter a valid perfume ID to remove: ");
            idToRemove = Integer.parseInt(scanner.nextLine());
        }

        MuskBasedArabicPerfume perfumeToRemove = null;
        for (MuskBasedArabicPerfume perfume : perfumeList) {
            if (perfume.getId() == idToRemove) {
                perfumeToRemove = perfume;
                break;
            }
        }

        if (perfumeToRemove != null) {
            perfumeList.remove(perfumeToRemove);
            System.out.println("Perfume removed successfully.");
        } else {
            System.out.println("Perfume not found.");
        }
    }

    public static void displayAllPerfumes() {
        if (perfumeList.isEmpty()) {
            System.out.println("Perfume list is empty.");
        } else {
            System.out.println("Displaying all Musk Based Arabic Perfumes:");
            for (MuskBasedArabicPerfume perfume : perfumeList) {
                System.out.println(perfume);
                System.out.println("----------------------------");
            }
        }
    }

    public static boolean checkIfIdExists(int idToCheck) {
        for (MuskBasedArabicPerfume perfume : perfumeList) {
            if (perfume.getId() == idToCheck) {
                return true;
            }
        }
        return false;
    }
}
