import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ArabicPerfumeService {
    public static Scanner scanner = new Scanner(System.in);
    static List<ArabicPerfume> arabicPerfumes = new ArrayList<>();

    public static void addNewPerfume() {

        ArabicPerfume arabicPerfume = new ArabicPerfume();

        // Perfume ID
        System.out.print("Enter the Arabic perfume ID: ");
        Integer id = Integer.parseInt(scanner.nextLine());
        while (id == null || id < 0 || checkIfPerfumeIdExists(id)) {
            System.out.print("Invalid input. Please enter a valid perfume ID: ");
            id = Integer.parseInt(scanner.nextLine());
        }
        arabicPerfume.setId(id);

        // Oud Type
        System.out.print("Enter perfume oud type: ");
        String oudType = scanner.nextLine();
        while (oudType == null || oudType.isEmpty()) {
            System.out.print("Invalid input. Please enter a valid oud type: ");
            oudType = scanner.nextLine();
        }
        arabicPerfume.setOudType(oudType);
        System.out.println("Perfume oud type added successfully!");

        // Alcohol-free check
        System.out.print("Is the perfume alcohol-free? (yes/no): ");
        String alcoholInput = scanner.nextLine().trim().toLowerCase();
        while (!alcoholInput.equals("yes") && !alcoholInput.equals("no")) {
            System.out.print("Invalid input. Please enter 'yes' or 'no': ");
            alcoholInput = scanner.nextLine().trim().toLowerCase();
        }
        boolean isAlcoholFree = alcoholInput.equals("yes");
        arabicPerfume.setAlcoholFree(isAlcoholFree);

        arabicPerfumes.add(arabicPerfume);
        System.out.println("The Arabic perfume has been added successfully!");
    }

    public static void editArabicPerfume() {

        System.out.print("Please enter the perfume ID to edit: ");
        Integer idToEdit = scanner.nextInt();
        scanner.nextLine();

        while (!checkIfPerfumeIdExists(idToEdit)) {
            System.out.print("Invalid input. Please enter a valid perfume ID: ");
            idToEdit = scanner.nextInt();
            scanner.nextLine();
        }

        ArabicPerfume arabicPerfumeToEdit = null;
        for (ArabicPerfume arabicPerfume : arabicPerfumes) {
            if (arabicPerfume.getId()==(idToEdit)) {
                arabicPerfumeToEdit = arabicPerfume;
                break;
            }
        }

        if (arabicPerfumeToEdit == null) {
            System.out.println("Unexpected error: perfume not found.");
            return;
        }

        System.out.println("What do you want to edit from the following:");
        System.out.println("1 - Arabic Perfume Oud Type");
        System.out.println("2 - Arabic Perfume Alcohol-Free Status");

        Integer choiceToEdit = scanner.nextInt();
        scanner.nextLine();

        if (choiceToEdit == 1) {
            System.out.println("Current oud type: " + arabicPerfumeToEdit.getOudType());
            System.out.print("Enter new oud type: ");
            String newOudType = scanner.nextLine();
            while (newOudType == null || newOudType.isEmpty()) {
                System.out.print("Invalid input. Please enter a new oud type: ");
                newOudType = scanner.nextLine();
            }
            arabicPerfumeToEdit.setOudType(newOudType);
            System.out.println("Oud type updated successfully.");
        } else if (choiceToEdit == 2) {
            System.out.println("Current alcohol-free status: " + (arabicPerfumeToEdit.isAlcoholFree() ? "Yes" : "No"));
            System.out.print("Is the perfume alcohol-free? (yes/no): ");
            String newAlcoholInput = scanner.nextLine().trim().toLowerCase();
            while (!newAlcoholInput.equals("yes") && !newAlcoholInput.equals("no")) {
                System.out.print("Invalid input. Please enter 'yes' or 'no': ");
                newAlcoholInput = scanner.nextLine().trim().toLowerCase();
            }
            arabicPerfumeToEdit.setAlcoholFree(newAlcoholInput.equals("yes"));
            System.out.println("Alcohol-free status updated successfully.");
        }
    }

    public static void removeArabicPerfume() {
        System.out.println("Choose an ID of a perfume to remove:");
        Integer userInput = scanner.nextInt();
        scanner.nextLine();

        if (userInput == null || userInput < 0) {
            System.out.println("Invalid input.");
        } else if (checkIfPerfumeIdExists(userInput)) {
            for (ArabicPerfume arabicPerfume : arabicPerfumes) {
                if (arabicPerfume.getId()==(userInput)) {
                    arabicPerfumes.remove(arabicPerfume);
                    System.out.println("Successfully deleted the perfume with ID: " + userInput);
                    break;
                }
            }
        } else {
            System.out.println("ID doesn't exist. Exiting.");
        }
    }

    public static void displayAllArabicPerfume() {
        System.out.println("Display all Arabic perfumes:");
        if (arabicPerfumes.isEmpty()) {
            System.out.println("Perfume list is empty.");
        } else {
            for (ArabicPerfume arabicPerfume : arabicPerfumes) {
                System.out.println(arabicPerfume.toString());
                System.out.println("*****************");
            }
        }
    }

    public static boolean checkIfPerfumeIdExists(int idToCheck) {
        for (ArabicPerfume arabicPerfume : arabicPerfumes) {
            if (arabicPerfume.getId()==(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}
