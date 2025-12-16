import java.util.ArrayList;
import java.util.Scanner;

public class AddressBook {
    ArrayList<Contact> contacts= new ArrayList<>();
    Scanner sc= new Scanner(System.in);
    public void  addContact(Contact contact){
        contacts.add(contact);
        System.out.println("Contact Added");
    }
    public void diaplayContacts(){
        if(contacts.isEmpty()){
            System.out.println("No contacts are available.");
        }
        else{
            for(Contact contact: contacts){
                System.out.println(contact);
            }
        }
    }
}
