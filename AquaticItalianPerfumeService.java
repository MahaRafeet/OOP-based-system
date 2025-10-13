import java.util.ArrayList;
import java.util.Scanner;

public class AquaticItalianPerfumeService {
    static ArrayList<AquaticItalianPerfume> aquaticPerfumeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addNewAquaticPerfume() {
        AquaticItalianPerfume perfume = new AquaticItalianPerfume();

        System.out.print("Enter Perfume ID: ");
        Integer id = Integer.parseInt(scanner.nextLine());
        while (id == null || id < 0 || checkIfIdExists(id)) {
            System.out.print("Invalid or existing ID. Enter again: ");
            id = Integer.parseInt(scanner.nextLine());
        }
        perfume.setId(id);

        System.out.print("Enter Marine Accord Type: ");
        String marineAccordType = scanner.nextLine();
        while (marineAccordType == null || marineAccordType.isBlank()) {
            System.out.print("Invalid input. Enter Marine Accord Type: ");
            marineAccordType = scanner.nextLine();
        }
        perfume.setMarineAccordType(marineAccordType);

        System.out.print("Enter Freshness Level (integer): ");
        int freshnessLevel = -1;
        try {
            freshnessLevel = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            freshnessLevel = -1;
        }
        while (freshnessLevel < 0) {
            System.out.print("Invalid input. Enter Freshness Level (non-negative integer): ");
            try {
                freshnessLevel = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                freshnessLevel = -1;
            }
        }
        perfume.setFreshnessLevel(freshnessLevel);

        System.out.print("Enter Inspiration Region: ");
        String inspirationRegion = scanner.nextLine();
        while (inspirationRegion == null || inspirationRegion.isBlank()) {
            System.out.print("Invalid input. Enter Inspiration Region: ");
            inspirationRegion = scanner.nextLine();
        }
        perfume.setInspirationRegion(inspirationRegion);

        aquaticPerfumeList.add(perfume);
        System.out.println("Aquatic Italian perfume added successfully!");
    }

    public static void editAquaticPerfume() {
        System.out.print("Enter the ID of the perfume to edit: ");
        Integer id = Integer.parseInt(scanner.nextLine());
        while (!checkIfIdExists(id)) {
            System.out.print("ID not found. Enter valid ID: ");
            id = Integer.parseInt(scanner.nextLine());
        }

        AquaticItalianPerfume perfumeToEdit = null;
        for (AquaticItalianPerfume perfume : aquaticPerfumeList) {
            if (perfume.getId().equals(id)) {
                perfumeToEdit = perfume;
                break;
            }
        }

        System.out.println("What do you want to edit?");
        System.out.println("1 - Marine Accord Type");
        System.out.println("2 - Freshness Level");
        System.out.println("3 - Inspiration Region");

        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 1) {
            System.out.print("Enter new Marine Accord Type: ");
            String newMarineAccordType = scanner.nextLine();
            while (newMarineAccordType == null || newMarineAccordType.isBlank()) {
                System.out.print("Invalid input. Enter Marine Accord Type: ");
                newMarineAccordType = scanner.nextLine();
            }
            perfumeToEdit.setMarineAccordType(newMarineAccordType);
            System.out.println("Marine Accord Type updated.");
        } else if (choice == 2) {
            System.out.print("Enter new Freshness Level (integer): ");
            int newFreshnessLevel = -1;
            try {
                newFreshnessLevel = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                newFreshnessLevel = -1;
            }
            while (newFreshnessLevel < 0) {
                System.out.print("Invalid input. Enter Freshness Level (non-negative integer): ");
                try {
                    newFreshnessLevel = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    newFreshnessLevel = -1;
                }
            }
            perfumeToEdit.setFreshnessLevel(newFreshnessLevel);
            System.out.println("Freshness Level updated.");
        } else if (choice == 3) {
            System.out.print("Enter new Inspiration Region: ");
            String newInspirationRegion = scanner.nextLine();
            while (newInspirationRegion == null || newInspirationRegion.isBlank()) {
                System.out.print("Invalid input. Enter Inspiration Region: ");
                newInspirationRegion = scanner.nextLine();
            }
            perfumeToEdit.setInspirationRegion(newInspirationRegion);
            System.out.println("Inspiration Region updated.");
        } else {
            System.out.println("Invalid choice.");
        }
    }

    public static void removeAquaticPerfume() {
        System.out.print("Enter ID to remove: ");
        Integer id = Integer.parseInt(scanner.nextLine());

        AquaticItalianPerfume toRemove = null;
        for (AquaticItalianPerfume perfume : aquaticPerfumeList) {
            if (perfume.getId().equals(id)) {
                toRemove = perfume;
                break;
            }
        }

        if (toRemove != null) {
            aquaticPerfumeList.remove(toRemove);
            System.out.println("Perfume removed.");
        } else {
            System.out.println("Perfume with that ID not found.");
        }
    }

    public static void displayAllAquaticPerfumes() {
        System.out.println("=== Aquatic Italian Perfumes ===");
        if (aquaticPerfumeList.isEmpty()) {
            System.out.println("No perfumes to display.");
        } else {
            for (AquaticItalianPerfume perfume : aquaticPerfumeList) {
                System.out.println("ID: " + perfume.getId());
                System.out.println("Marine Accord Type: " + perfume.getMarineAccordType());
                System.out.println("Freshness Level: " + perfume.getFreshnessLevel());
                System.out.println("Inspiration Region: " + perfume.getInspirationRegion());
                System.out.println("-----------------------------");
            }
        }
    }

    public static boolean checkIfIdExists(int idToCheck) {
        for (AquaticItalianPerfume perfume : aquaticPerfumeList) {
            if (perfume.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}
