import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ItalianPerfumeService{
    public static Scanner scanner =new Scanner(System.in);
    static List<ItalianPerfume>italianPerfumes=new ArrayList<>();
    public static void addNewPerfume() {

         ItalianPerfume italianPerfume=new ItalianPerfume();
            //perfume Id
            System.out.print("Enter The Italian perfume ID: ");
            Integer id = Integer.parseInt(scanner.nextLine());
            while (id == null || id < 0 || checkIfPerfumeIdExists(id)) {
                System.out.print("Invalid input. Please enter a valid perfume ID:");
                id = Integer.parseInt(scanner.nextLine());
            }
            italianPerfume.setId(id);

            //Floral notes
            System.out.print("Enter perfume floral notes (comma separated): ");
            String notesInput = scanner.nextLine();
            List<String> italianNotes = Arrays.asList(notesInput.split("\\s*,\\s*"));
            italianPerfume.setFloralNotes(italianNotes);
            System.out.println("Perfume floral Note added successfully!");
        // Designer Label
        System.out.print("Please Enter the Italian perfume designer Label : ");
        String designerLabel =scanner.nextLine();
        while(designerLabel==null || designerLabel.isEmpty()){
            System.out.print("Invalid designer label Please enter a Valid designer label :");
            designerLabel =scanner.nextLine();
        }
        italianPerfume.setDesignerLabel(designerLabel);
        italianPerfumes.add(italianPerfume);
        System.out.println("The Italian Perfume is Added successfully ");
    }





    public static void editItalianPerfume() {

        System.out.print("Please Enter the perfume ID to Edit :");
        Integer idToEdit = scanner.nextInt();
        scanner.nextLine();
        while (!checkIfPerfumeIdExists(idToEdit)) {
            System.out.print("Invalid input. Please enter a valid perfume ID:");
            idToEdit = scanner.nextInt();
            scanner.nextLine();
        }
        // Search for the perfume by ID
        ItalianPerfume italianPerfumeToEdit= null;
        for (ItalianPerfume italianPerfume : italianPerfumes) {
            if (italianPerfume.getId()==(idToEdit)) {
                italianPerfumeToEdit = italianPerfume;  // Found the perfume
                break;
            }
        }
        if (italianPerfumeToEdit == null) {
            System.out.println("Unexpected error: perfume not found.");
            return;
        }

        System.out.println("What do you want to Edit from the following :");
        System.out.println("1- Italian Perfume Floral Notes");
        System.out.println("2- Italian Perfume Designer label");
        Integer choiceToEdit = scanner.nextInt();
        scanner.nextLine();
        if (choiceToEdit == 1) {
            //  Now you can access and modify the perfume's Floral Notes
            System.out.println("The Old floral Notes for this perfume : " + italianPerfumeToEdit.getFloralNotes());
            System.out.print("Enter new floral Notes(comma separated): ");
            String newFloralNotes = scanner.nextLine();
            while (newFloralNotes == null || newFloralNotes.isEmpty()) {
                System.out.println("Invalid input , please Enter new floral Notes(comma separated):");
                newFloralNotes = scanner.nextLine();
            }
            List<String> floralNotes = Arrays.asList(newFloralNotes.split("\\s*,\\s*"));

            italianPerfumeToEdit.setFloralNotes(floralNotes); // Updating the floral notes
            System.out.println("Perfume floral Notes Updated Successfully ");
        }
        else if (choiceToEdit == 2) {
            System.out.println("perfume Designer label was: " + italianPerfumeToEdit.getDesignerLabel());
            System.out.print("Enter new Designer label:");
            String newDesignerLabel = scanner.nextLine();
            while (newDesignerLabel == null || newDesignerLabel.isEmpty()) {
                System.out.print("Invalid input , please enter new Designer label :");
                newDesignerLabel = scanner.nextLine();
            }
            italianPerfumeToEdit.setDesignerLabel(newDesignerLabel);
            System.out.println("Designer label is successfully updated ! ");
        }


    }

    public static void removeItalianPerfume() {
        System.out.println("Choose an ID of a perfume to Remove:");
        Integer userInput = scanner.nextInt();
        scanner.nextLine(); // consume newline

        if (userInput == null || userInput < 0) {
            System.out.println("Invalid input");
        } else if (checkIfPerfumeIdExists(userInput)) {
            ItalianPerfume perfumeToRemove = null;
            for (ItalianPerfume perfume : italianPerfumes) {
                if (perfume.getId()==(userInput)) {
                    perfumeToRemove = perfume;
                    break;
                }
            }

            if (perfumeToRemove != null) {
                italianPerfumes.remove(perfumeToRemove); // ✅ Safe removal after loop
                System.out.println("You successfully deleted the perfume with ID: " + userInput);
            } else {
                System.out.println("Unexpected error: perfume not found.");
            }
        } else {
            System.out.println("ID doesn't exist, exiting.");
        }
    }


    public static void displayAllItalianPerfume() {
        System.out.println("Display all perfumes ");
        if (italianPerfumes.isEmpty()) {
            System.out.println("Perfume list is empty ");
        } else {
            for (ItalianPerfume italianPerfume : italianPerfumes) {
                System.out.println(italianPerfume.toString());
                System.out.println("*****************");
            }

        }
    }

    // checks if the id is in perfume list  or not.
    public static boolean checkIfPerfumeIdExists(int idToCheck) {
        for (ItalianPerfume italianPerfume : italianPerfumes) {
            if (italianPerfume.getId() == idToCheck) {
                return true;
            }
        }
        return false;
    }


}



