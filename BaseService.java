import java.util.ArrayList;
import java.util.Scanner;
import java.util.Date;

public class BaseService {
    static ArrayList<BaseEntity> entitiesList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public void addNewBaseEntity() {
        BaseEntity entity = new BaseEntity();
        //add new entity id
        System.out.print("Enter the entity Id : ");
        Integer id = Integer.parseInt(scanner.nextLine());
        while (id < 0 || checkIfIdExists(id)) {
            System.out.println("Invalid id , please enter new Id : ");
            id = Integer.parseInt(scanner.nextLine());
        }
        entity.setId(id);
        //add entity created date
        entity.setCreatedDate((new Date().toString()));
        // //add entity updated date
        entity.setUpdatedDate(new Date().toString());
        entitiesList.add(entity);

    }

    public void editBaseEntity() {
        System.out.print("Enter the id of the Entity you want to edit :");
        Integer idToEdit = Integer.parseInt(scanner.nextLine());
        while (idToEdit < 0 || !checkIfIdExists(idToEdit)) {
            System.out.println("Invalid id , please enter Id to edit : ");
            idToEdit = Integer.parseInt(scanner.nextLine());
        }
        BaseEntity baseEntityToEdit = null;
        for (BaseEntity baseEntity : entitiesList) {
            if (baseEntity.getId() == idToEdit) {
                baseEntityToEdit = baseEntity;
                break;
            }
        }
        if (baseEntityToEdit == null) {
            System.out.println("The entity not found");
            return;
        }
        System.out.print("Please choose what you want to edit : ");
        System.out.println("1-created date ");
        System.out.println("2- updated date ");
        System.out.println("3-Exit");
        Integer userChoice = scanner.nextInt();
        scanner.nextLine();
        if (userChoice == 1) {
            String newCreatedDate = new Date().toString();
            baseEntityToEdit.setCreatedDate(newCreatedDate);
            System.out.println("Created date updated successfully to  " + newCreatedDate);
        } else if (userChoice == 2) {
            String newUpdatedDate = new Date().toString();
            baseEntityToEdit.setUpdatedDate(newUpdatedDate);
            System.out.println("Updated date updated successfully to  " + newUpdatedDate);
        } else if (userChoice == 3) {
            System.out.println("Updated cancelled ");
        } else {
            System.out.println("Invalid choice");
        }
    }

    public void removeBaseEntity() {
        System.out.print("Enter the id of the Entity to remove:");
        Integer idToRemove = scanner.nextInt();
        scanner.nextLine();
        while (idToRemove < 0 || !checkIfIdExists(idToRemove)) {
            System.out.println("Invalid id, please enter a valid Id to remove : ");
            idToRemove = Integer.parseInt(scanner.nextLine());
        }
        BaseEntity entityToremove = null;
        for (BaseEntity entity : entitiesList) {
            if (entity.getId()==(idToRemove)) {
                entityToremove = entity;
                break;
            }
        }
        if (entityToremove != null) {
            entitiesList.remove(entityToremove);
            System.out.println("Entity removed successfully ");
        } else {
            System.out.println("Entity could not be found.");
        }
    }
    public void displayAllEntities() {
        if (entitiesList.isEmpty()) {
            System.out.println("The Entities List is Empty ");
            return;
        }
            System.out.println("Display all Entities ");
            for (BaseEntity entity : entitiesList) {
                System.out.println(entity);
            }
        }
    // checks if the id is in Entity list  or not.
    public static Boolean checkIfIdExists(Integer idToCheck) {
        for (BaseEntity entity : entitiesList) {
            if (idToCheck == entity.getId()) {
                return true;

            }
        }
        return false;


    }




}
