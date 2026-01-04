import java.util.ArrayList;
import java.util.Scanner;

public class AddressBook {
    String bookName;
    String bookType;
    ArrayList<Contact> contacts=new ArrayList<>();
    Scanner sc=new Scanner(System.in);

    public AddressBook(String bookName, String bookType) {
        this.bookName = bookName;
        this.bookType = bookType;
    }

    public void addContact(Contact contact){
        contacts.add(contact);
        System.out.println("Contact Added to Address Book: "+bookName+" ("+bookType+")");
    }

    public String getBookType() {
        return bookType;
    }

    public int getContactsCount(){
        return contacts.size();
    }

    public void displayContacts(){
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
    public void SortByNameForCity(String city){
        ArrayList<Contact> cityContacts=new ArrayList<>();
        for(Contact contact:contacts){
            if(contact.getCity().equalsIgnoreCase(city)){
                cityContacts.add(contact);
            }
        }
        if(cityContacts.isEmpty()){
            System.out.println("No contacts found for city: "+city);
            return;
        }
        for(int i=0;i<cityContacts.size()-1;i++){
            for(int j=i+1;j<cityContacts.size();j++){
                if(cityContacts.get(i).getFirstName().compareToIgnoreCase(cityContacts.get(j).getFirstName())>0){
                    Contact temp=cityContacts.get(i);
                    cityContacts.set(i,cityContacts.get(j));
                    cityContacts.set(j,temp);
                }
            }
        }
        System.out.println("Contacts in "+city+" sorted alphabetically:");
        for(Contact contact:cityContacts){
            System.out.println(contact);
        }
    }
}
