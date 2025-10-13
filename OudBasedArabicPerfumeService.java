import java.util.ArrayList;
import java.util.Scanner;

public class OudBasedArabicPerfumeService {
    static ArrayList<OudBasedArabicPerfume> perfumeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addNewPerfume() {
        String continueAdding = "yes";

        while (continueAdding.equals("yes")) {
            OudBasedArabicPerfume perfume = new OudBasedArabicPerfume();

            // ID
            System.out.print("Enter the perfume ID: ");
            Integer id = Integer.parseInt(scanner.nextLine());
            while (id == null || id < 0 || checkIfIdExists(id)) {
                System.out.print("Invalid or existing ID. Enter a new perfume ID: ");
                id = Integer.parseInt(scanner.nextLine());
            }
            perfume.setId(id);

            // Oud Origin
            System.out.print("Enter Oud Origin (e.g., Cambodian): ");
            String origin = scanner.nextLine();
            while (origin == null || origin.isBlank()) {
                System.out.print("Invalid input. Enter Oud Origin again: ");
                origin = scanner.nextLine();
            }
            perfume.setOudOrigin(origin);

            // Oil Concentration
            System.out.print("Enter Oil Concentration (e.g., 25.5): ");
            double concentration = Double.parseDouble(scanner.nextLine());
            while (concentration <= 0) {
                System.out.print("Invalid input. Enter valid Oil Concentration: ");
                concentration = Double.parseDouble(scanner.nextLine());
            }
            perfume.setOilConcentration(concentration);

            perfumeList.add(perfume);
            System.out.println("Oud Based Arabic Perfume added successfully!");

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

        OudBasedArabicPerfume perfumeToEdit = null;
        for (OudBasedArabicPerfume perfume : perfumeList) {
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
        System.out.println("1 - Oud Origin");
        System.out.println("2 - Oil Concentration");
        System.out.print("Enter your choice: ");
        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 1) {
            System.out.print("Enter new Oud Origin: ");
            String newOrigin = scanner.nextLine();
            while (newOrigin == null || newOrigin.isBlank()) {
                System.out.print("Invalid input. Enter Oud Origin again: ");
                newOrigin = scanner.nextLine();
            }
            perfumeToEdit.setOudOrigin(newOrigin);
            System.out.println("Oud Origin updated.");
        } else if (choice == 2) {
            System.out.print("Enter new Oil Concentration: ");
            double newConc = Double.parseDouble(scanner.nextLine());
            while (newConc <= 0) {
                System.out.print("Invalid input. Enter valid Oil Concentration: ");
                newConc = Double.parseDouble(scanner.nextLine());
            }
            perfumeToEdit.setOilConcentration(newConc);
            System.out.println("Oil Concentration updated.");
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

        OudBasedArabicPerfume perfumeToRemove = null;
        for (OudBasedArabicPerfume perfume : perfumeList) {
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
            System.out.println("Displaying all Oud Based Arabic Perfumes:");
            for (OudBasedArabicPerfume perfume : perfumeList) {
                System.out.println(perfume);
                System.out.println("----------------------------");
            }
        }
    }

    public static boolean checkIfIdExists(int idToCheck) {
        for (OudBasedArabicPerfume perfume : perfumeList) {
            if (perfume.getId() == idToCheck) {
                return true;
            }
        }
        return false;
    }
}
