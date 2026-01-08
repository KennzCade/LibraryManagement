package com.mycompany.libararymanagement;
import java.util.*;

/**
 *
 * @author readi
 */

// Book class
class Book { 
    String title;
    String author;
    boolean isAvailable = true;
    
    public Book(String title, String author){ 
        this.title = title;
        this.author = author;
    }
    
    public void displayBook(){ 
        System.out.println("Title: " + title );
        System.out.println("Author: " + author );
        System.out.println("Available: " +(isAvailable ? "Yes" : "No"));
    }
    
    public void borrowBook() { 
        if (isAvailable){ 
            isAvailable = false;
            System.out.println("Book borrowed successfully");
        } else { 
            System.out.println("Book is not available");
        }
    }
    
    public void returnBook() { 
        isAvailable = true;
        System.out.println("Book returned!");
    }
}

// Library class
class Library {
    ArrayList<Book> books = new ArrayList<>();
    
    public void addBook(Book book){ 
        books.add(book);
    }
    
    public void displayBooks(){
        if (books.isEmpty()) { 
            System.out.println("There are no books.");
            return;
        }
        for (Book book : books){ 
            book.displayBook();
            System.out.println();
        }
    }
    
    public Book searchBookByTitle(String title){
        for (Book book : books){ 
            if(book.title.equalsIgnoreCase(title)){ 
                return book;
            }
        }
        return null;
    }
}

// Main class
public class LibararyManagement {

    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);
        Library library = new Library();
        
        library.addBook(new Book("One Piece", "Oda"));
        library.addBook(new Book("The Hunger Games", "Suzzane Collins"));
        library.addBook(new Book("Chainsaw Man", "Tatsuki Fujimoto"));
        
        int choice = 0;
        
        do{
            System.out.println("----Kavish Library---");
            System.out.println("1. Display all books");
            System.out.println("2. Borrow a book");
            System.out.println("3. Return a book");
            System.out.println("4. Search a book title");
            System.out.println("5. Close");
            System.out.print("Select your choice: ");
            
            // Read entire line and parse integer safely
            String input = a.nextLine();
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number between 1 and 5.");
                continue; // restart loop
            }
            
            switch(choice){ 
                case 1:
                    library.displayBooks();
                    break;
                    
                case 2:
                    System.out.print("Enter book title to borrow: ");
                    String borrowTitle = a.nextLine();
                    Book borrowBook = library.searchBookByTitle(borrowTitle);
                    if(borrowBook != null){ 
                        borrowBook.borrowBook();
                    } else { 
                        System.out.println("Book not found!");
                    }
                    break;
                    
                case 3:
                    System.out.print("Enter book title to return: ");
                    String returnTitle = a.nextLine();
                    Book returnBook = library.searchBookByTitle(returnTitle);
                    if(returnBook != null){ 
                        returnBook.returnBook();
                    } else { 
                        System.out.println("Book not found!");
                    }
                    break;
                    
                case 4:
                    System.out.print("Enter a book title to search: ");
                    String searchTitle = a.nextLine();
                    Book searchedBook = library.searchBookByTitle(searchTitle);
                    if (searchedBook != null) { 
                        searchedBook.displayBook();
                    } else { 
                        System.out.println("Book not found!");
                    }
                    break;
                    
                case 5:
                    System.out.println("Closing the program");
                    break;
                    
                default:
                    System.out.println("Please try again! Wrong choice");
            }
        } while (choice != 5);
        
        a.close();
    }
}
