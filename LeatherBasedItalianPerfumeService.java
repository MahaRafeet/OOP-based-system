import java.util.ArrayList;
import java.util.Scanner;

public class LeatherBasedItalianPerfumeService {
    static ArrayList<LeatherBasedItalianPerfume> perfumeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addNewPerfume() {
        String continueAdding = "yes";

        while (continueAdding.equals("yes")) {
            LeatherBasedItalianPerfume perfume = new LeatherBasedItalianPerfume();

            // ID
            System.out.print("Enter the perfume ID: ");
            Integer id = Integer.parseInt(scanner.nextLine());
            while (id == null || id < 0 || checkIfIdExists(id)) {
                System.out.print("Invalid or existing ID. Enter a new perfume ID: ");
                id = Integer.parseInt(scanner.nextLine());
            }
            perfume.setId(id);

            // Leather Type Accent
            System.out.print("Enter Leather Type Accent: ");
            String leatherType = scanner.nextLine();
            while (leatherType == null || leatherType.isBlank()) {
                System.out.print("Invalid input. Enter Leather Type Accent again: ");
                leatherType = scanner.nextLine();
            }
            perfume.setLeatherTypeAccent(leatherType);

            // Occasion Suitability
            System.out.print("Enter Occasion Suitability: ");
            String occasion = scanner.nextLine();
            while (occasion == null || occasion.isBlank()) {
                System.out.print("Invalid input. Enter Occasion Suitability again: ");
                occasion = scanner.nextLine();
            }
            perfume.setOccasionSuitability(occasion);

            perfumeList.add(perfume);
            System.out.println("Leather Based Italian Perfume added successfully!");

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

        LeatherBasedItalianPerfume perfumeToEdit = null;
        for (LeatherBasedItalianPerfume perfume : perfumeList) {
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
        System.out.println("1 - Leather Type Accent");
        System.out.println("2 - Occasion Suitability");
        System.out.print("Enter your choice: ");
        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 1) {
            System.out.print("Enter new Leather Type Accent: ");
            String newLeather = scanner.nextLine();
            while (newLeather == null || newLeather.isBlank()) {
                System.out.print("Invalid input. Enter Leather Type Accent again: ");
                newLeather = scanner.nextLine();
            }
            perfumeToEdit.setLeatherTypeAccent(newLeather);
            System.out.println("Leather Type Accent updated.");
        } else if (choice == 2) {
            System.out.print("Enter new Occasion Suitability: ");
            String newOccasion = scanner.nextLine();
            while (newOccasion == null || newOccasion.isBlank()) {
                System.out.print("Invalid input. Enter Occasion Suitability again: ");
                newOccasion = scanner.nextLine();
            }
            perfumeToEdit.setOccasionSuitability(newOccasion);
            System.out.println("Occasion Suitability updated.");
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

        LeatherBasedItalianPerfume perfumeToRemove = null;
        for (LeatherBasedItalianPerfume perfume : perfumeList) {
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
            System.out.println("Displaying all Leather Based Italian Perfumes:");
            for (LeatherBasedItalianPerfume perfume : perfumeList) {
                System.out.println(perfume);
                System.out.println("----------------------------");
            }
        }
    }
    public static boolean checkIfIdExists(int idToCheck) {
        for (LeatherBasedItalianPerfume perfume : perfumeList) {
            if (perfume.getId() == idToCheck) {
                return true;
            }
        }
        return false;
    }
}