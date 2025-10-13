import java.util.ArrayList;
import java.util.Scanner;

public class ChypreFrenchPerfumeService {
    static ArrayList<ChypreFrenchPerfume> perfumeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addNewPerfume() {
        ChypreFrenchPerfume perfume = new ChypreFrenchPerfume();
        String continueAdding = "yes";

        while (continueAdding.equals("yes")) {
            // ID
            System.out.print("Enter the perfume ID: ");
            Integer id = Integer.parseInt(scanner.nextLine());
            while (id == null || id < 0 || checkIfIdExists(id)) {
                System.out.print("Invalid or existing ID. Enter a new perfume ID: ");
                id = Integer.parseInt(scanner.nextLine());
            }
            perfume.setId(id);

            // Oakmoss Concentration
            System.out.print("Enter Oakmoss Concentration (double >= 0): ");
            double oakmoss = Double.parseDouble(scanner.nextLine());
            while (oakmoss < 0) {
                System.out.print("Invalid input. Please enter a positive value: ");
                oakmoss = Double.parseDouble(scanner.nextLine());
            }
            perfume.setOakmossConcentration(oakmoss);

            // Top Notes
            System.out.print("Enter Top Notes: ");
            String topNotes = scanner.nextLine();
            while (topNotes == null || topNotes.isBlank()) {
                System.out.print("Invalid input. Enter Top Notes again: ");
                topNotes = scanner.nextLine();
            }
            perfume.setTopNotes(topNotes);

            // Patchouli Intensity
            System.out.print("Enter Patchouli Intensity (integer >= 0): ");
            int intensity = Integer.parseInt(scanner.nextLine());
            while (intensity < 0) {
                System.out.print("Invalid input. Enter a valid Patchouli Intensity: ");
                intensity = Integer.parseInt(scanner.nextLine());
            }
            perfume.setPatchouliIntensity(intensity);

            perfumeList.add(perfume);
            System.out.println("Chypre French Perfume added successfully!");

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

        ChypreFrenchPerfume perfumeToEdit = null;
        for (ChypreFrenchPerfume perfume : perfumeList) {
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
        System.out.println("1 - Oakmoss Concentration");
        System.out.println("2 - Top Notes");
        System.out.println("3 - Patchouli Intensity");
        System.out.print("Enter your choice: ");
        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 1) {
            System.out.print("Enter new Oakmoss Concentration: ");
            double newOakmoss = Double.parseDouble(scanner.nextLine());
            while (newOakmoss < 0) {
                System.out.print("Invalid value. Enter a positive Oakmoss Concentration: ");
                newOakmoss = Double.parseDouble(scanner.nextLine());
            }
            perfumeToEdit.setOakmossConcentration(newOakmoss);
            System.out.println("Oakmoss Concentration updated.");

        } else if (choice == 2) {
            System.out.print("Enter new Top Notes: ");
            String newTopNotes = scanner.nextLine();
            while (newTopNotes == null || newTopNotes.isBlank()) {
                System.out.print("Invalid input. Enter Top Notes again: ");
                newTopNotes = scanner.nextLine();
            }
            perfumeToEdit.setTopNotes(newTopNotes);
            System.out.println("Top Notes updated.");

        } else if (choice == 3) {
            System.out.print("Enter new Patchouli Intensity: ");
            int newIntensity = Integer.parseInt(scanner.nextLine());
            while (newIntensity < 0) {
                System.out.print("Invalid value. Enter a valid Patchouli Intensity: ");
                newIntensity = Integer.parseInt(scanner.nextLine());
            }
            perfumeToEdit.setPatchouliIntensity(newIntensity);
            System.out.println("Patchouli Intensity updated.");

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

        ChypreFrenchPerfume perfumeToRemove = null;
        for (ChypreFrenchPerfume perfume : perfumeList) {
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
            System.out.println("Displaying all Chypre French Perfumes:");
            for (ChypreFrenchPerfume perfume : perfumeList) {
                System.out.println(perfume);
                System.out.println("----------------------------");
            }
        }
    }

    public static boolean checkIfIdExists(int idToCheck) {
        for (ChypreFrenchPerfume perfume : perfumeList) {
            if (perfume.getId() == idToCheck) {
                return true;
            }
        }
        return false;
    }
}
