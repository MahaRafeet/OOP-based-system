import java.util.ArrayList;
import java.util.Scanner;

public class SpicyArabicPerfumeService {
    static ArrayList<SpicyArabicPerfume> perfumeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addNewPerfume() {
        String continueAdding = "yes";

        while (continueAdding.equals("yes")) {
            SpicyArabicPerfume perfume = new SpicyArabicPerfume();

            // ID
            System.out.print("Enter the perfume ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            while (id < 0 || checkIfIdExists(id)) {
                System.out.print("Invalid or duplicate ID. Enter a new ID: ");
                id = Integer.parseInt(scanner.nextLine());
            }
            perfume.setId(id);

            // Dominant Spice
            System.out.print("Enter Dominant Spice (e.g., saffron, cardamom): ");
            String spice = scanner.nextLine();
            while (spice == null || spice.isBlank()) {
                System.out.print("Invalid input. Enter a spice: ");
                spice = scanner.nextLine();
            }
            perfume.setDominantSpice(spice);

            // Warmth Level
            System.out.print("Enter Warmth Level (1 to 10): ");
            int warmth = Integer.parseInt(scanner.nextLine());
            while (warmth < 1 || warmth > 10) {
                System.out.print("Invalid input. Enter Warmth Level between 1 and 10: ");
                warmth = Integer.parseInt(scanner.nextLine());
            }
            perfume.setWarmthLevel(warmth);

            // Attar Purity
            System.out.print("Is it pure attar oil? (yes/no): ");
            String purityInput = scanner.nextLine().toLowerCase();
            while (!purityInput.equals("yes") && !purityInput.equals("no")) {
                System.out.print("Invalid input. Please enter 'yes' or 'no': ");
                purityInput = scanner.nextLine().toLowerCase();
            }
            perfume.setAttarPurity(purityInput.equals("yes"));

            perfumeList.add(perfume);
            System.out.println("Spicy Arabic Perfume added successfully!");

            System.out.print("Do you want to add more? (yes/no): ");
            continueAdding = scanner.nextLine().toLowerCase();
        }
    }

    public static void editPerfume() {
        System.out.print("Enter the perfume ID to edit: ");
        int idToEdit = Integer.parseInt(scanner.nextLine());
        while (!checkIfIdExists(idToEdit)) {
            System.out.print("ID not found. Enter a valid ID: ");
            idToEdit = Integer.parseInt(scanner.nextLine());
        }

        SpicyArabicPerfume perfumeToEdit = null;
        for (SpicyArabicPerfume perfume : perfumeList) {
            if (perfume.getId() == idToEdit) {
                perfumeToEdit = perfume;
                break;
            }
        }

        if (perfumeToEdit == null) {
            System.out.println("Unexpected error: perfume not found.");
            return;
        }

        System.out.println("What do you want to edit?");
        System.out.println("1 - Dominant Spice");
        System.out.println("2 - Warmth Level");
        System.out.println("3 - Attar Purity");
        System.out.print("Enter your choice: ");
        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 1) {
            System.out.print("Enter new Dominant Spice: ");
            String newSpice = scanner.nextLine();
            while (newSpice.isBlank()) {
                System.out.print("Invalid input. Enter spice: ");
                newSpice = scanner.nextLine();
            }
            perfumeToEdit.setDominantSpice(newSpice);
            System.out.println("Dominant Spice updated.");
        } else if (choice == 2) {
            System.out.print("Enter new Warmth Level (1-10): ");
            int newWarmth = Integer.parseInt(scanner.nextLine());
            while (newWarmth < 1 || newWarmth > 10) {
                System.out.print("Invalid input. Enter between 1 and 10: ");
                newWarmth = Integer.parseInt(scanner.nextLine());
            }
            perfumeToEdit.setWarmthLevel(newWarmth);
            System.out.println("Warmth Level updated.");
        } else if (choice == 3) {
            System.out.print("Is it pure attar oil? (yes/no): ");
            String newPurity = scanner.nextLine().toLowerCase();
            while (!newPurity.equals("yes") && !newPurity.equals("no")) {
                System.out.print("Invalid input. Please enter 'yes' or 'no': ");
                newPurity = scanner.nextLine().toLowerCase();
            }
            perfumeToEdit.setAttarPurity(newPurity.equals("yes"));
            System.out.println("Attar Purity updated.");
        } else {
            System.out.println("Invalid choice.");
        }
    }

    public static void removePerfume() {
        System.out.print("Enter the perfume ID to remove: ");
        int idToRemove = Integer.parseInt(scanner.nextLine());
        while (!checkIfIdExists(idToRemove)) {
            System.out.print("ID not found. Enter a valid perfume ID: ");
            idToRemove = Integer.parseInt(scanner.nextLine());
        }

        SpicyArabicPerfume perfumeToRemove = null;
        for (SpicyArabicPerfume perfume : perfumeList) {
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
            System.out.println("Displaying all Spicy Arabic Perfumes:");
            for (SpicyArabicPerfume perfume : perfumeList) {
                System.out.println(perfume);
                System.out.println("-----------");
            }
        }
    }

    public static boolean checkIfIdExists(int id) {
        for (SpicyArabicPerfume perfume : perfumeList) {
            if (perfume.getId() == id) {
                return true;
            }
        }
        return false;
    }
}
