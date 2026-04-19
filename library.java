import java.util.*;

class Book {
    int id;
    String name;
    String author;

    Book(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
    }
}

public class LibraryApp {

    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n1.Add  2.View  3.Update  4.Delete  5.Exit");
            int ch = sc.nextInt();

            switch (ch) {
                case 1: addBook(); break;
                case 2: viewBooks(); break;
                case 3: updateBook(); break;
                case 4: deleteBook(); break;
                case 5: System.exit(0);
            }
        }
    }

    // ADD
    static void addBook() {
        System.out.print("Enter ID Name Author: ");
        int id = sc.nextInt();
        String name = sc.next();
        String author = sc.next();

        books.add(new Book(id, name, author));
        System.out.println("Book added!");
    }

    // VIEW
    static void viewBooks() {
        for (Book b : books) {
            System.out.println(b.id + " " + b.name + " " + b.author);
        }
    }

    // UPDATE
    static void updateBook() {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id) {
                System.out.print("Enter new Name and Author: ");
                b.name = sc.next();
                b.author = sc.next();
                System.out.println("Updated!");
                return;
            }
        }
        System.out.println("Book not found");
    }

    // DELETE
    static void deleteBook() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        books.removeIf(b -> b.id == id);
        System.out.println("Deleted!");
    }
}