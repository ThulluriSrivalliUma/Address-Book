import java.util.ArrayList;
import java.util.Scanner;

public class AddressBook {
    ArrayList<Contact> contacts = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void addContact(Contact contact) {
        contacts.add(contact);
        System.out.println("Contact Added");
    }

    public void diaplayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts are available.");
        } else {
            for (Contact contact : contacts) {
                System.out.println(contact);
            }
        }
    }
    public void editContact (String name){
        for (Contact contact : contacts) {
            if (contact.getFirstName().equalsIgnoreCase(name)) {
                        System.out.println("Contact Found. You can edit the contact now.");
                        System.out.println("Enter new Address");
                        contact.setAddress(sc.nextLine());
                        System.out.println("Enter new City");
                        contact.setCity(sc.nextLine());
                        System.out.println("Enter new State");
                        contact.setState(sc.nextLine());
                        System.out.println("Enter new Phone Number");
                        contact.setPhoneNumber(sc.nextLine());
                        System.out.println("Enter new Email");
                        contact.setEmail(sc.nextLine());
                        System.out.println("Enter new Pin Code");
                        contact.setPinCode(sc.nextInt());
                        System.out.println("Contact Updated Successfully.");
                        return;
            }
        }
    }
}
