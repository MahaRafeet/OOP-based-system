import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class PerfumeDriver {
    static ArrayList<Perfume> perfumeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        displayMenu();
    }
    public static void displayMenu() {
        String choice = "";
        while (!choice.equals("q")) {
            System.out.println("===== Perfume Management Menu =====");
            System.out.println("1-Add a New Perfume");
            System.out.println("2-Edit an Existing Perfume");
            System.out.println("3-Remove a Perfume");
            System.out.println("4-Display All Perfumes");
            System.out.println("Enter (q)+(Enter) to Exit the menu ");
            System.out.println("==============================");
            System.out.print("Please enter your choice:");
            choice = scanner.nextLine();
            if (choice.equals("1")) {
                addNewPerfume();
            } else if (choice.equals("2")) {
                editPerfume();
            } else if (choice.equals("3")) {
                removePerfume();
            } else if (choice.equals("4")) {
                displayAllPerfume();
            } else if (!choice.equals("q")) {
                System.out.println("Invalid choice.Please Try Again");
            }

        }
        System.out.println("Exiting Perfume Manager Menu. Goodbye!");

    }

    public static void addNewPerfume() {

        String continueAdding = "yes";
        while (continueAdding.equals("yes")) {
            Perfume perfume = new Perfume();
            //perfume Id
            System.out.print("Enter The perfume ID: ");
            Integer id = Integer.parseInt(scanner.nextLine());
            while (id == null || id < 0 || checkIfPerfumeIdExists(id)) {
                System.out.print("Invalid input. Please enter a valid perfume ID:");
                id = Integer.parseInt(scanner.nextLine());
            }
            perfume.setId(id);
            //perfume name
            System.out.print("Enter the perfume name : ");
            String name = scanner.nextLine();
            while (name == null || name.isEmpty() || name.isBlank()) {
                System.out.println("Invalid input. Please enter a valid perfume name:");
                name = scanner.nextLine();
            }
            perfume.setName(name);
            //perfume volume
            System.out.print("Enter volume in ml: ");
            Integer volume = Integer.parseInt(scanner.nextLine());
            while (volume == null || volume <= 0) {
                System.out.print("Invalid input. Please enter a valid perfume Volume:");
                volume = Integer.parseInt(scanner.nextLine());
            }
            perfume.setVolume(volume);
            //perfume concentration
            System.out.print("Enter perfume concentration (e.g. Eau de Parfum): ");
            String concentration = scanner.nextLine();
            while (concentration == null || concentration.isBlank()) {
                System.out.print("Invalid input. Please enter a valid perfume Concentration:");
                concentration = scanner.nextLine();
            }
            perfume.setConcentration(concentration);
            //perfume notes
            System.out.print("Enter perfume notes (comma separated): ");
            String notesInput = scanner.nextLine();
            List<String> notes = Arrays.asList(notesInput.split("\\s*,\\s*"));
            perfume.setNotes(notes);
            perfumeList.add(perfume);

            System.out.println("Perfume added successfully!");
            System.out.println("Do you want to add more perfumes? (yes/No) ");
            continueAdding = scanner.nextLine().toLowerCase();

        }

    }

    public static void editPerfume() {

        System.out.print("Please Enter the perfume ID to Edit :");
        Integer idToEdit = scanner.nextInt();
        scanner.nextLine();
        while (!checkIfPerfumeIdExists(idToEdit)) {
            System.out.print("Invalid input. Please enter a valid perfume ID:");
            idToEdit = scanner.nextInt();
            scanner.nextLine();
        }
        // Search for the perfume by ID
        Perfume perfumeToEdit = null;
        for (Perfume perfume : perfumeList) {
            if (perfume.getId().equals(idToEdit)) {
                perfumeToEdit = perfume;  // Found the perfume
                break;
            }
        }
        if (perfumeToEdit == null) {
            System.out.println("Unexpected error: perfume not found.");
            return;
        }

        System.out.println("What do you want to Edit from the following :");
        System.out.println("1-Perfume name");
        System.out.println("2-Perfume Volume");
        System.out.println("3-Perfume Concentration");
        System.out.println("4-Perfume Notes");
        Integer choiceToEdit = scanner.nextInt();
        scanner.nextLine();
        if (choiceToEdit == 1) {
            //  Now you can access and modify the perfume's name
            System.out.println("Perfume found: " + perfumeToEdit.getName());
            System.out.print("Enter new name: ");
            String newName = scanner.nextLine();
            // Validate input (cannot be blank or empty)
            while (newName.isBlank()) {
                System.out.print("Invalid input. Please enter a non-empty name: ");
                newName = scanner.nextLine();
            }

            perfumeToEdit.setName(newName); // Updating the name
            System.out.println("Perfume name Updated Successfully ");
        } else if (choiceToEdit == 2) {
            System.out.println("perfume volume was: " + perfumeToEdit.getVolume());
            System.out.print("Enter new Volume :");
            Integer newVolume = scanner.nextInt();
            while (newVolume <= 0) {
                System.out.print("Invalid input , please enter new Volume :");
                newVolume = scanner.nextInt();
                scanner.nextLine();
            }
            perfumeToEdit.setVolume(newVolume);
            System.out.println("Volume is successfully updated ! ");
        } else if (choiceToEdit == 3) {
            System.out.println("Perfume Concentration was  " + perfumeToEdit.getConcentration());
            System.out.print("Enter new Concentration (e.g. Eau de Parfum) : ");
            String newConcentration = scanner.nextLine();
            while (newConcentration.isBlank()) {
                System.out.print("Invalid input , Enter new Concentration : ");
                newConcentration = scanner.nextLine();
            }
            perfumeToEdit.setConcentration(newConcentration);
            System.out.println("Concentration Updated successfully");
        } else if (choiceToEdit == 4) {
            System.out.println("Perfume Notes was  " + perfumeToEdit.getNotes());
            System.out.print("Enter perfume notes (comma separated): ");
            String newNotes = scanner.nextLine();
            while (newNotes.isBlank()) {
                System.out.print("Invalid input , Enter new notes : ");
                newNotes = scanner.nextLine();
            }
            //now split and set notesList
            List<String> notes = Arrays.asList(newNotes.split("\\s*,\\s*"));
            perfumeToEdit.setNotes(notes);
            System.out.println("Perfume Notes Updated successfully");
        }

    }

    public static void removePerfume() {
        System.out.println("Choose an ID of a perfume to Remove");
        Integer userInput = scanner.nextInt();
        if (userInput == null || userInput < 0) {
            System.out.println("Invalid input");
        } else if (checkIfPerfumeIdExists(userInput)) {
            for (Perfume currentPerfume : perfumeList) {
                if (currentPerfume.getId().equals(userInput)) {
                    perfumeList.remove(currentPerfume);
                    System.out.println("You successfully delete the perfume with ID :  " + userInput);
                }
            }
        } else {
            System.out.println("Id doesn't exist, Exiting");
        }
    }

    public static void displayAllPerfume() {
        System.out.println("Display all perfumes ");
        if (perfumeList.isEmpty()) {
            System.out.println("Perfume list is empty ");
        } else {
            for (Perfume perfume : perfumeList) {
                System.out.println(perfume.toString());
                System.out.println("*****************");
            }

        }
    }

    // checks if the id is in perfume list  or not.
    public static boolean checkIfPerfumeIdExists(int idToCheck) {
        for (Perfume perfume : perfumeList) {
            if (perfume.getId() == idToCheck) {
                return true;
            }
        }
        return false;
    }


}