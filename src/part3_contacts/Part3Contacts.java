package part3_contacts;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Part3Contacts {
    private static final String DELETED = "DELETED";
    private final String[] contacts = new String[1000];
    private final Scanner input;
    // Number of occupied slots, including deleted slots, to keep contact numbers stable.
    private int size;

    private Part3Contacts(Scanner input) {
        this.input = input;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            new Part3Contacts(input).run();
        } catch (NoSuchElementException endOfInput) {
            System.out.println("\nInput closed.");
        }
    }

    // Part 3. Contacts database menu
    private void run() {
        while (true) {
            System.out.println("\nContacts database");
            System.out.println("1. Add contacts       2. Show contacts");
            System.out.println("3. Search contacts    4. Edit contact");
            System.out.println("5. Delete contact     6. Delete all");
            System.out.println("7. Add samples        0. Exit");
            switch (readLine("Choose an option: ")) {
                case "1" -> addContacts();
                case "2" -> showContacts();
                case "3" -> searchContacts();
                case "4" -> editContact();
                case "5" -> deleteContact();
                case "6" -> deleteAll();
                case "7" -> addSamples();
                case "0" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Choose a number from 0 to 7.");
            }
        }
    }

    // Part 3. Add contacts
    private void addContacts() {
        System.out.println("Enter one contact per line. Press Enter on a blank line to finish.");
        while (size < contacts.length) {
            String contact = readLine("Contact: ");
            if (contact.isEmpty()) {
                return;
            }
            if (DELETED.equals(contact)) {
                System.out.println("Please enter a different value. DELETED marks deleted contacts.");
                continue;
            }
            contacts[size++] = contact;
        }
        System.out.println("The contacts array is full.");
    }

    // Part 3. Show contacts
    private void showContacts() {
        printMatches("");
    }

    // Part 3. Search contacts
    private void searchContacts() {
        String phrase = readLine("Search phrase (case-sensitive): ");
        if (phrase.isEmpty()) {
            System.out.println("Enter a nonempty search phrase.");
            return;
        }
        printMatches(phrase);
    }

    private void printMatches(String phrase) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (!DELETED.equals(contacts[i]) && contacts[i].contains(phrase)) {
                System.out.println((i + 1) + ". " + contacts[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println(phrase.isEmpty() ? "No contacts to show." : "No matching contacts.");
        }
    }

    // Part 3. Edit contact
    private void editContact() {
        int index = selectContact();
        if (index == -1) {
            return;
        }
        String replacement = readLine("New contact (leave blank to cancel): ");
        if (replacement.isEmpty()) {
            return;
        }
        if (DELETED.equals(replacement)) {
            System.out.println("Please enter a different value. DELETED marks deleted contacts.");
            return;
        }
        contacts[index] = replacement;
        System.out.println("Contact updated.");
    }

    // Part 3. Delete contact
    private void deleteContact() {
        int index = selectContact();
        if (index != -1) {
            contacts[index] = DELETED;
            System.out.println("Contact deleted.");
        }
    }

    // Part 3. Delete all contacts
    private void deleteAll() {
        Arrays.fill(contacts, "");
        size = 0;
        System.out.println("All contacts cleared.");
    }

    // Part 3. Add sample contacts
    private void addSamples() {
        String[] samples = {"Anna Lee | anna@example.com", "Mark Hill | mark@example.com"};
        int added = 0;
        for (String sample : samples) {
            if (size == contacts.length) {
                break;
            }
            contacts[size++] = sample;
            added++;
        }
        System.out.println("Sample contacts added: " + added);
        if (added < samples.length) {
            System.out.println("The contacts array is full.");
        }
    }

    private int selectContact() {
        String choice = readLine("Enter the contact number: ");
        try {
            int number = Integer.parseInt(choice);
            if (number >= 1 && number <= size && !DELETED.equals(contacts[number - 1])) {
                System.out.println("Selected: " + contacts[number - 1]);
                return number - 1;
            }
        } catch (NumberFormatException ignored) {
            // Non-numeric input is handled with the same message as an invalid number.
        }
        System.out.println("No active contact with that number.");
        return -1;
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return input.nextLine().strip();
    }
}
