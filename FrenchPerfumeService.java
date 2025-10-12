import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
    public class FrenchPerfumeService{
        public static Scanner scanner =new Scanner(System.in);
        static List<FrenchPerfume> frenchPerfumes =new ArrayList<>();
        public static void addNewPerfume() {

            FrenchPerfume frenchPerfume=new FrenchPerfume();
            //perfume Id
            System.out.print("Enter The French perfume ID: ");
            Integer id = Integer.parseInt(scanner.nextLine());
            while (id == null || id < 0 || checkIfPerfumeIdExists(id)) {
                System.out.print("Invalid input. Please enter a valid perfume ID:");
                id = Integer.parseInt(scanner.nextLine());
            }
            frenchPerfume.setId(id);

            //citrus Note
            System.out.print("Enter perfume citrus Note (comma separated): ");
            String notesInput = scanner.nextLine();
            List<String> citrusNote = Arrays.asList(notesInput.split("\\s*,\\s*"));
            frenchPerfume.setCitrusNote(citrusNote);
            System.out.println("Perfume citrus Note added successfully!");
            // Fashion brand

            System.out.print("Please Enter the Italian perfume designer Label : ");
            String fashionBrand =scanner.nextLine();
            while(fashionBrand==null || fashionBrand.isEmpty()){
                System.out.print("Invalid Fashion brand Please enter a Valid brand:");
                fashionBrand =scanner.nextLine();
            }
            frenchPerfume.setFashionBrand(fashionBrand);
            frenchPerfumes.add(frenchPerfume);
            System.out.println("The french Perfume is Added successfully ");
        }





        public static void editFrenchPerfume() {

            System.out.print("Please Enter the perfume ID to Edit :");
            Integer idToEdit = scanner.nextInt();
            scanner.nextLine();
            while (!checkIfPerfumeIdExists(idToEdit)) {
                System.out.print("Invalid input. Please enter a valid perfume ID:");
                idToEdit = scanner.nextInt();
                scanner.nextLine();
            }
            // Search for the perfume by ID
            FrenchPerfume frenchPerfumeToEdit= null;
            for (FrenchPerfume frenchPerfume : frenchPerfumes) {
                if (frenchPerfume.getId()==(idToEdit)) {
                    frenchPerfumeToEdit = frenchPerfume;  // Found the perfume
                    break;
                }
            }
            if (frenchPerfumeToEdit == null) {
                System.out.println("Unexpected error: perfume not found.");
                return;
            }

            System.out.println("What do you want to Edit from the following :");
            System.out.println("1- French Perfume citrus Note");
            System.out.println("2- French Perfume Fashion Brand");
            Integer choiceToEdit = scanner.nextInt();
            scanner.nextLine();
            if (choiceToEdit == 1) {
                //  Now you can access and modify the perfume's citrus Note
                System.out.println("The Old citrus Note for this perfume : " + frenchPerfumeToEdit.getCitrusNote());
                System.out.print("Enter new citrus Note(comma separated): ");
                String citrusNotes = scanner.nextLine();
                while (citrusNotes == null || citrusNotes.isEmpty()) {
                    System.out.println("Invalid input , please Enter new floral Notes(comma separated):");
                    citrusNotes = scanner.nextLine();
                }
                List<String> citrusNote = Arrays.asList(citrusNotes.split("\\s*,\\s*"));

                frenchPerfumeToEdit.setCitrusNote(citrusNote); // Updating the floral notes
                System.out.println("Perfume citrus Note Updated Successfully ");
            }
            else if (choiceToEdit == 2) {
                System.out.println("Perfume designer label was: " + frenchPerfumeToEdit.getFashionBrand());
                System.out.print("Enter new designer label: ");
                String fashionBrand = scanner.nextLine();

                while (fashionBrand == null || fashionBrand.isEmpty()) {
                    System.out.print("Invalid input. Please enter a new fashion Brand: ");
                    fashionBrand = scanner.nextLine();
                }

                frenchPerfumeToEdit.setFashionBrand(fashionBrand);
                System.out.println("Fashion Brand is successfully updated!");
            }

        }

        public static void removeFrenchPerfume() {
            System.out.println("Choose an ID of a perfume to Remove");
            Integer userInput = scanner.nextInt();
            if (userInput == null || userInput < 0) {
                System.out.println("Invalid input");
            } else if (checkIfPerfumeIdExists(userInput)) {
                for (FrenchPerfume frenchPerfume : frenchPerfumes) {
                    if (frenchPerfume.getId()==(userInput)) {
                        frenchPerfumes.remove(frenchPerfume);
                        System.out.println("You successfully delete the perfume with ID :  " + userInput);
                        break;
                    }
                }
            } else {
                System.out.println("Id doesn't exist, Exiting");
            }
        }

        public static void displayAllFrenchPerfume() {
            System.out.println("Display all perfumes ");
            if (frenchPerfumes.isEmpty()) {
                System.out.println("Perfume list is empty ");
            } else {
                for (FrenchPerfume frenchPerfume : frenchPerfumes) {
                    System.out.println(frenchPerfume.toString());
                    System.out.println("*****************");
                }

            }
        }

        // checks if the id is in perfume list  or not.
        public static boolean checkIfPerfumeIdExists(int idToCheck) {
            for (FrenchPerfume frenchPerfume : frenchPerfumes) {
                if (frenchPerfume.getId() == idToCheck) {
                    return true;
                }
            }
            return false;
        }


    }




