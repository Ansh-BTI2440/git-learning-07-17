package day7;

import java.util.*;

class Contact {
    private int number;
    private String name;
    private String email;
    private int age;

    public Contact(int number, String name, String email, int age) {
        this.number = number;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public int getNumber() { 
        return number; 
    }
    public String getName() { 
        return name; 
    }
    public String getEmail() { 
        return email; 
    }
    public int getAge() { 
        return age; 
    }

    public void setNumber(int number) { 
        this.number = number; 
    }
    public void setName(String name) { 
        this.name = name; 
    }
    public void setEmail(String email) { 
        this.email = email; 
    }
    public void setAge(int age) { 
        this.age = age; 
    }

    public String toString() {
        return "Number: " + number + ", Name: " + name +
                ", Email: " + email + ", Age: " + age;
    }
}


class AgeInvalidException extends Exception {
    public AgeInvalidException(String msg) {
        super(msg);
    }
}

class InvalidEmailException extends Exception {
    public InvalidEmailException(String msg) {
        super(msg);
    }
}


class ContactManager {

    public void addContacts(HashMap<Integer, Contact> contacts, int n, Scanner sc) {

        for (int i = 0; i < n; i++) {
            try {
                System.out.println("\nEnter Contact " + (i + 1) + " Details");

                System.out.print("Contact Number: ");
                int number = sc.nextInt();
                sc.nextLine();

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();

                if (contacts.containsKey(number)) {
                    System.out.println("Contact number already exists. Skipping contact.");
                    continue;
                }

                if (age < 0)
                    throw new AgeInvalidException("Invalid Age");

                if (!(email.contains("@") && email.endsWith(".com")))
                    throw new InvalidEmailException("Invalid Email");

                contacts.put(number, new Contact(number, name, email, age));
                System.out.println("Contact added successfully");

            } catch (AgeInvalidException | InvalidEmailException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void removeContactsByName(HashMap<Integer, Contact> contacts, String name) {

        boolean found = false;

        Iterator<Map.Entry<Integer, Contact>> it = contacts.entrySet().iterator();

        while (it.hasNext()) {
            Map.Entry<Integer, Contact> entry = it.next();

            if (entry.getValue().getName().equals(name)) {
                it.remove();
                found = true;
            }
        }

        if (found)
            System.out.println("Contacts removed successfully for name: " + name);
        else
            System.out.println("No contacts found with name: " + name);
    }

    public void editContact(HashMap<Integer, Contact> contacts, int number, Contact contact) {

        if (contacts.containsKey(number)) {
            contacts.put(number, contact);
            System.out.println("Contact updated successfully");
        } else {
            System.out.println("Contact number not found. Update failed.");
        }
    }

    public void displayContactThreshold(HashMap<Integer, Contact> contacts, int startAge, int endAge) {

        if (contacts.isEmpty()) {
            System.out.println("No contacts available");
            return;
        }

        boolean found = false;

        System.out.println("Contacts with age between " + startAge + " and " + endAge + ":");

        for (Contact c : contacts.values()) {
            if (c.getAge() >= startAge && c.getAge() <= endAge) {
                System.out.println(c);
                found = true;
            }
        }

        if (!found)
            System.out.println("No contacts found in the age range " + startAge + " to " + endAge);
    }

    public void displayContactThreshold(HashMap<Integer, Contact> contacts, String nameFilter) {

        if (contacts.isEmpty()) {
            System.out.println("No contacts available");
            return;
        }

        boolean found = false;

        System.out.println("Contacts starting with '" + nameFilter + "':");

        for (Contact c : contacts.values()) {
            if (c.getName().startsWith(nameFilter)) {
                System.out.println(c);
                found = true;
            }
        }

        if (!found)
            System.out.println("No contacts found starting with '" + nameFilter + "'");
    }
}


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Integer, Contact> contacts = new HashMap<>();
        ContactManager manager = new ContactManager();

        System.out.print("Enter number of contacts: ");
        int n = sc.nextInt();

        manager.addContacts(contacts, n, sc);

        sc.nextLine();
        System.out.print("\nEnter name to remove: ");
        String removeName = sc.nextLine();

        manager.removeContactsByName(contacts, removeName);

        System.out.println("\nEnter Contact Details to Update");

        System.out.print("Contact Number: ");
        int number = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();

        Contact contact = new Contact(number, name, email, age);
        manager.editContact(contacts, number, contact);

        System.out.print("\nEnter Start Age: ");
        int startAge = sc.nextInt();

        System.out.print("Enter End Age: ");
        int endAge = sc.nextInt();

        manager.displayContactThreshold(contacts, startAge, endAge);

        sc.nextLine();

        System.out.print("\nEnter Name Filter: ");
        String filter = sc.nextLine();

        manager.displayContactThreshold(contacts, filter);

        sc.close();
    }
}