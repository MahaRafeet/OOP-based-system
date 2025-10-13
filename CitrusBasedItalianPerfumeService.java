import java.util.ArrayList;
import java.util.Scanner;

public class CitrusBasedItalianPerfumeService {
    static ArrayList<CitrusBasedItalianPerfume> citrusPerfumeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addNewCitrusPerfume() {
        CitrusBasedItalianPerfume perfume = new CitrusBasedItalianPerfume();
        System.out.print("Enter Perfume ID: ");
        Integer id = Integer.parseInt(scanner.nextLine());
        while (id == null || id < 0 || checkIfIdExists(id)) {
            System.out.print("Invalid or existing ID. Enter again: ");
            id = Integer.parseInt(scanner.nextLine());
        }
        perfume.setId(id);

        System.out.print("Enter Citrus Variety: ");
        String citrus = scanner.nextLine();
        while (citrus == null || citrus.isBlank()) {
            System.out.print("Invalid input. Enter Citrus Variety: ");
            citrus = scanner.nextLine();
        }
        perfume.setCitrusVariety(citrus);

        System.out.print("Enter Longevity Hours: ");
        Integer longevity = Integer.parseInt(scanner.nextLine());
        while (longevity == null || longevity < 0) {
            System.out.print("Invalid input. Enter Longevity Hours: ");
            longevity = Integer.parseInt(scanner.nextLine());
        }
        perfume.setLongevityHours(longevity);

        System.out.print("Enter Sillage Intensity (1-10): ");
        Integer sillage = Integer.parseInt(scanner.nextLine());
        while (sillage == null || sillage < 1 || sillage > 10) {
            System.out.print("Invalid input. Enter Sillage Intensity (1-10): ");
            sillage = Integer.parseInt(scanner.nextLine());
        }
        perfume.setSillageIntensity(sillage);

        citrusPerfumeList.add(perfume);
        System.out.println("Citrus perfume added successfully!");
    }

    public static void editCitrusPerfume() {
        System.out.print("Enter the ID of the perfume to edit: ");
        Integer id = Integer.parseInt(scanner.nextLine());
        while (!checkIfIdExists(id)) {
            System.out.print("ID not found. Enter valid ID: ");
            id = Integer.parseInt(scanner.nextLine());
        }

        CitrusBasedItalianPerfume perfumeToEdit = null;
        for (CitrusBasedItalianPerfume perfume : citrusPerfumeList) {
            if (perfume.getId().equals(id)) {
                perfumeToEdit = perfume;
                break;
            }
        }

        System.out.println("What do you want to edit?");
        System.out.println("1 - Citrus Variety");
        System.out.println("2 - Longevity Hours");
        System.out.println("3 - Sillage Intensity");

        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 1) {
            System.out.print("Enter new Citrus Variety: ");
            String newCitrus = scanner.nextLine();
            perfumeToEdit.setCitrusVariety(newCitrus);
            System.out.println("Citrus Variety updated.");
        } else if (choice == 2) {
            System.out.print("Enter new Longevity Hours: ");
            int newLongevity = Integer.parseInt(scanner.nextLine());
            perfumeToEdit.setLongevityHours(newLongevity);
            System.out.println("Longevity updated.");
        } else if (choice == 3) {
            System.out.print("Enter new Sillage Intensity (1-10): ");
            int newSillage = Integer.parseInt(scanner.nextLine());
            perfumeToEdit.setSillageIntensity(newSillage);
            System.out.println("Sillage Intensity updated.");
        } else {
            System.out.println("Invalid choice.");
        }
    }

    public static void removeCitrusPerfume() {
        System.out.print("Enter ID to remove: ");
        Integer id = Integer.parseInt(scanner.nextLine());

        CitrusBasedItalianPerfume toRemove = null;
        for (CitrusBasedItalianPerfume perfume : citrusPerfumeList) {
            if (perfume.getId().equals(id)) {
                toRemove = perfume;
                break;
            }
        }

        if (toRemove != null) {
            citrusPerfumeList.remove(toRemove);
            System.out.println("Perfume removed.");
        } else {
            System.out.println("Perfume with that ID not found.");
        }
    }

    public static void displayAllCitrusPerfumes() {
        System.out.println("=== Citrus-Based Italian Perfumes ===");
        if (citrusPerfumeList.isEmpty()) {
            System.out.println("No perfumes to display.");
        } else {
            for (CitrusBasedItalianPerfume perfume : citrusPerfumeList) {
                System.out.println("ID: " + perfume.getId());
                System.out.println("Citrus Variety: " + perfume.getCitrusVariety());
                System.out.println("Longevity Hours: " + perfume.getLongevityHours());
                System.out.println("Sillage Intensity: " + perfume.getSillageIntensity());
                System.out.println("-----------------------------");
            }
        }
    }

    public static boolean checkIfIdExists(int idToCheck) {
        for (CitrusBasedItalianPerfume perfume : citrusPerfumeList) {
            if (perfume.getId().equals(idToCheck)) {
                return true;
            }
        }
        return false;
    }
}
