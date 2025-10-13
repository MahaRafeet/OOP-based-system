import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class GourmandFrenchPerfumeService {
    static ArrayList<GourmandFrenchPerfume> perfumeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addNewPerfume() {
        String continueAdding = "yes";

        while (continueAdding.equals("yes")) {
            GourmandFrenchPerfume perfume = new GourmandFrenchPerfume();

            // ID
            System.out.print("Enter the perfume ID: ");
            Integer id = Integer.parseInt(scanner.nextLine());
            while (id == null || id < 0 || checkIfIdExists(id)) {
                System.out.print("Invalid or existing ID. Enter a new perfume ID: ");
                id = Integer.parseInt(scanner.nextLine());
            }
            perfume.setId(id);

            // Edible Notes
            System.out.print("Enter Edible Notes (comma separated): ");
            String notesInput = scanner.nextLine();
            while (notesInput == null || notesInput.isBlank()) {
                System.out.print("Invalid input. Enter Edible Notes again: ");
                notesInput = scanner.nextLine();
            }
            List<String> notes = Arrays.asList(notesInput.split("\\s*,\\s*"));
            perfume.setEdibleNotes(notes);

            // Sweetness Level
            System.out.print("Enter Sweetness Level (integer >= 0): ");
            int sweetness = Integer.parseInt(scanner.nextLine());
            while (sweetness < 0) {
                System.out.print("Invalid input. Enter a valid Sweetness Level: ");
                sweetness = Integer.parseInt(scanner.nextLine());
            }
            perfume.setSweetnessLevel(sweetness);

            perfumeList.add(perfume);
            System.out.println("Gourmand French Perfume added successfully!");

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

        GourmandFrenchPerfume perfumeToEdit = null;
        for (GourmandFrenchPerfume perfume : perfumeList) {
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
        System.out.println("1 - Edible Notes");
        System.out.println("2 - Sweetness Level");
        System.out.print("Enter your choice: ");
        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 1) {
            System.out.print("Enter new Edible Notes (comma separated): ");
            String newNotes = scanner.nextLine();
            while (newNotes == null || newNotes.isBlank()) {
                System.out.print("Invalid input. Enter Edible Notes again: ");
                newNotes = scanner.nextLine();
            }
            List<String> notes = Arrays.asList(newNotes.split("\\s*,\\s*"));
            perfumeToEdit.setEdibleNotes(notes);
            System.out.println("Edible Notes updated.");

        } else if (choice == 2) {
            System.out.print("Enter new Sweetness Level: ");
            int newSweetness = Integer.parseInt(scanner.nextLine());
            while (newSweetness < 0) {
                System.out.print("Invalid input. Enter a valid Sweetness Level: ");
                newSweetness = Integer.parseInt(scanner.nextLine());
            }
            perfumeToEdit.setSweetnessLevel(newSweetness);
            System.out.println("Sweetness Level updated.");

        } else {
            System.out.println("Invalid choice.");
        }
    }

    public static void removePerfume() {
        System.out.print("Enter the perfume ID to remove: ");
        int idToRemove = Integer.parseInt(scanner.nextLine());
        while (!checkIfIdExists(idToRemove)) {
            System.out.print("Invalid ID. Please enter an existing perfume ID: ");
            idToRemove = Integer.parseInt(scanner.nextLine());
        }

        GourmandFrenchPerfume perfumeToRemove = null;
        for (GourmandFrenchPerfume perfume : perfumeList) {
            if (perfume.getId() == idToRemove) {
                perfumeToRemove = perfume;
                break;
            }
        }

        if (perfumeToRemove != null) {
            perfumeList.remove(perfumeToRemove);
            System.out.println("Perfume removed successfully.");
        } else {
            System.out.println("Perfume could not be found.");
        }
    }

    public static void displayAllPerfumes() {
        if (perfumeList.isEmpty()) {
            System.out.println("Perfume list is empty.");
        } else {
            System.out.println("Displaying all Gourmand French Perfumes:");
            for (GourmandFrenchPerfume perfume : perfumeList) {
                System.out.println(perfume);
                System.out.println("----------------------------");
            }
        }
    }

    public static boolean checkIfIdExists(int idToCheck) {
        for (GourmandFrenchPerfume perfume : perfumeList) {
            if (perfume.getId() == idToCheck) {
                return true;
            }
        }
        return false;
    }
}
