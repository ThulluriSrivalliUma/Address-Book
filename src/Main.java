import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Address Book Program in AddressBookMain class on Master Branch");
        Scanner sc=new Scanner(System.in);
        Map<String,AddressBook> addressBookMap=new HashMap<>();
        boolean running=true;

        while (running) {
            System.out.println("Select the type of Address book");
            System.out.println("1. Add New Address book");
            System.out.println("2. Select Address book");
            System.out.println("3. Count contacts by Address Book Type");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice=sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Address Book Name: ");
                    String bookName=sc.nextLine();
                    System.out.print("Enter Address Book Type (Family/Friends/Profession): ");
                    String bookType=sc.nextLine();
                    if (addressBookMap.containsKey(bookName)){
                        System.out.println("Address Book contains this name already.");
                    } else{
                        addressBookMap.put(bookName,new AddressBook(bookName,bookType));
                        System.out.println("Address Book created successfully.");
                    }
                    break;
                case 2:
                    System.out.print("Enter Address Book Name to select: ");
                    String selectedBook=sc.nextLine();
                    AddressBook addressBook=addressBookMap.get(selectedBook);
                    if (addressBook==null) {
                        System.out.println("Address Book not found.");
                    } else {
                        addressBookMenu(addressBook,sc);
                    }
                    break;
                case 3:
                    contactsByType(addressBookMap,sc);
                    break;
                case 4:
                    running=false;
                    System.out.println("Exiting Address Book System.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
        private static void addressBookMenu(AddressBook addressBook, Scanner sc) {
        boolean running=true;
        while (running) {
            System.out.println("Address Book Menu: ");
            System.out.println("1. Add Contact ");
            System.out.println("2. Display contact ");
            System.out.println("3. Edit existing contact ");
            System.out.println("4. Deleting existing contact ");
            System.out.println("5. Count by City ");
            System.out.println("6. Count by State ");
            System.out.println("7. Contacts sorted by City name");
            System.out.println("8. Exit ");
            System.out.println("Enter the choice: ");
            int choice =sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("Enter First name: ");
                    String firstName=sc.nextLine();
                    System.out.println("Enter Last name: ");
                    String lastName=sc.nextLine();
                    System.out.println("Enter Address: ");
                    String address=sc.nextLine();
                    System.out.println("Enter City: ");
                    String city=sc.nextLine();
                    System.out.println("Enter State: ");
                    String state=sc.nextLine();
                    System.out.println("Enter Phone number: ");
                    String phoneNumber=sc.nextLine();
                    System.out.println("Enter Email: ");
                    String email=sc.nextLine();
                    System.out.println("Enter Zip code: ");
                    int zipCode=sc.nextInt();
                    sc.nextLine();
                    Contact contact=new Contact(firstName, lastName, address, city, state, phoneNumber, email, zipCode);
                    addressBook.addContact(contact);
                    break;
                case 2:
                    addressBook.displayContacts();
                    break;
                case 3:
                    System.out.println("Enter the first name of the contact to edit: ");
                    String nameToEdit=sc.nextLine();
                    addressBook.editContact(nameToEdit);
                    break;
                case 4:
                    System.out.println("Enter the first name of the contact to delete: ");
                    String nameToDelete=sc.nextLine();
                    addressBook.deleteContact(nameToDelete);
                    break;
                case 5:
                    System.out.println("Enter City to count contacts: ");
                    String cityToCount=sc.nextLine();
                    int countCity=addressBook.countByCity(cityToCount);
                    System.out.println("Number of contacts in "+cityToCount+": "+countCity);
                    break;

                case 6:
                    System.out.println("Enter State to count contacts: ");
                    String stateToCount=sc.nextLine();
                    int countState=addressBook.countByState(stateToCount);
                    System.out.println("Number of contacts in "+stateToCount+": "+countState);
                    break;
                case 7:
                    System.out.println("Enter City name: ");
                    String cityName=sc.nextLine();
                    addressBook.SortByNameForCity(cityName);
                    break;
                case 8:
                    running=false;
                    System.out.println("Exiting Address Book.");
                    break;
                default:
                    System.out.println("Enter a valid number.");
            }
        }
    }
    private static void contactsByType(Map<String,AddressBook> addressBookMap, Scanner sc) {
        System.out.print("Enter Address Book Type to count contacts (Family/Friends/Profession): ");
        String type=sc.nextLine();
        int totalCount=0;
        for (AddressBook book:addressBookMap.values()) {
            if (book.getBookType().equalsIgnoreCase(type)) {
                totalCount+=book.getContactsCount();
            }
        }
        System.out.println("Total contacts in Address Books of type " + type + ": " + totalCount);
    }
}
