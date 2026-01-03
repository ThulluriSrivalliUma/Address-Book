import java.util.ArrayList;
import java.util.Scanner;

public class AddressBook {
    ArrayList<Contact> contacts=new ArrayList<>();
    Scanner sc=new Scanner(System.in);

    public void addContact(Contact contact){
        contacts.add(contact);
        System.out.println("Contact Added");
    }

    public void diaplayContacts(){
        if (contacts.isEmpty()){
            System.out.println("No contacts are available.");
        } else {
            for (Contact contact:contacts){
                System.out.println(contact);
            }
        }
    }
    public void  deleteContact(String name){
        for (int i=0;i<contacts.size();i++){
            if (contacts.get(i).getFirstName().equalsIgnoreCase(name)) {
                contacts.remove(i);
                System.out.println("Contact Removed Successfully.");
                return;
            }
        }
        System.out.println("Contact not found.");
    }
    public void editContact (String name){
        for (Contact contact:contacts){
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
    public int countByCity(String city){
        int count=0;
        for (Contact contact:contacts){
            if (contact.getCity().equalsIgnoreCase(city)){
                count++;
            }
        }
        return count;
    }
    public int countByState(String state){
        int count=0;
        for (Contact contact:contacts){
            if (contact.getState().equalsIgnoreCase(state)){
                count++;
            }
        }
        return count;
    }
}
