class Book {
    private int bookId;
    private String title;
    private double price;

    public Book(int bookId, String title, double price) {
        this.bookId = bookId;
        this.title = title;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
        System.out.println();
    }
}

public class BookDemo {
    public static void main(String[] args) {
        Book[] books = new Book[5];
        books[0] = new Book(101, "Java Programming", 450);
        books[1] = new Book(102, "Data Structures", 550);
        books[2] = new Book(103, "Algorithms", 600);
        books[3] = new Book(104, "Database Systems", 500);
        books[4] = new Book(105, "Operating Systems", 650);

        System.out.println("Books with price greater than 500:");
        for (Book b : books) {
            if (b.getPrice() > 500) {
                b.display();
            }
        }

        double total = 0;
        for (Book b : books) {
            total += b.getPrice();
        }
        double avg = total / books.length;
        System.out.println("Average price of all books: " + avg);
    }
}
