package libraryapp;

import java.util.Scanner;

public class LibraryApp {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            BookCollection collection = new BookCollection();
            
            // Pre-added books
            collection.addBook(new Book(1, "Java Programming", "James Gosling"));
            collection.addBook(new Book(2, "OOP Concepts", "Bjarne Stroustrup"));
            
            int choice;
            
            do {
                System.out.println("\n===== LIBRARY MENU =====");
                System.out.println("1. Add Book");
                System.out.println("2. Display All Books");
                System.out.println("3. Borrow Book");
                System.out.println("4. Return Book");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                
                choice = sc.nextInt();
                sc.nextLine(); // clear buffer
                
                switch (choice) {
                    
                    case 1 -> {
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();
                        
                        collection.addBook(new Book(id, title, author));
                        System.out.println("Book added successfully!");
                    }
                    
                    case 2 -> {
                        System.out.println("\nAll Books:");
                        collection.displayAllBooks();
                    }
                    
                    case 3 -> {
                        System.out.print("Enter Book ID to Borrow: ");
                        int bid = sc.nextInt();
                        try {
                            Book book = collection.getBook(bid);
                            book.borrow();
                            System.out.println("Book Borrowed Successfully!");
                        } catch (BookNotAvailableException | InvalidBookIdException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                    
                    case 4 -> {
                        System.out.print("Enter Book ID to Return: ");
                        int rid = sc.nextInt();
                        try {
                            Book book = collection.getBook(rid);
                            book.returnItem();
                            System.out.println("Book Returned Successfully!");
                        } catch (InvalidBookIdException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                    
                    
                    case 5 -> System.out.println("Exiting...");
                    
                    default -> System.out.println("Invalid choice! Try again.");
                }
                
            } while (choice != 5);
        }
    }
}
