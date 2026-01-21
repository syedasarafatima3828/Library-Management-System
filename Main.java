import java.io.*;
import java.util.*;

// Book class (NOT public)
class Book {
    private int id;
    private String title;
    private String author;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public int getId() {
        return id;
    }

    public String toString() {
        return id + "," + title + "," + author;
    }
}

// Library class (NOT public)
class Library {
    private static final String FILE_NAME = "library.txt";

    public void addBook(Book book) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(book.toString() + "\n");
            System.out.println("Book added successfully!");
        } catch (IOException e) {
            System.out.println("Error while adding book.");
        }
    }

    public void viewBooks() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("\nID | Title | Author");
            while ((line = br.readLine()) != null) {
                System.out.println(line.replace(",", " | "));
            }
        } catch (IOException e) {
            System.out.println("No books found.");
        }
    }

    public void searchBook(int id) {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (Integer.parseInt(data[0]) == id) {
                    System.out.println("Book Found: " + data[1] + " by " + data[2]);
                    return;
                }
            }
            System.out.println("Book not found.");
        } catch (IOException e) {
            System.out.println("Error while searching.");
        }
    }

    public void removeBook(int id) {
        File input = new File(FILE_NAME);
        File temp = new File("temp.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(input));
             FileWriter fw = new FileWriter(temp)) {

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (Integer.parseInt(data[0]) != id) {
                    fw.write(line + "\n");
                } else {
                    found = true;
                }
            }

            input.delete();
            temp.renameTo(input);

            System.out.println(found ? "Book removed!" : "Book not found.");
        } catch (IOException e) {
            System.out.println("Error while removing.");
        }
    }
}

// Main class (ONLY public class)
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        while (true) {
            System.out.println("\n1.Add  2.View  3.Search  4.Remove  5.Exit");
            System.out.print("Choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    lib.addBook(new Book(id, title, author));
                    break;

                case 2:
                    lib.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    lib.searchBook(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    lib.removeBook(sc.nextInt());
                    break;

                case 5:
                    System.out.println("Exit");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}