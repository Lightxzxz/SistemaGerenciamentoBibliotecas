package model;

public class Book {
    public String title;
    public String author;
    public int year;
    public String isbn;
    public String category;
    public int copies;
    public Publisher publisher;

    public Book(String title, String author, int year, String isbn, String category, int copies, Publisher publisher) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.isbn = isbn;
        this.category = category;
        this.copies = copies;
        this.publisher = publisher;
    }

    public boolean emprestar() {
        if (copies > 0) {
            copies--;
            return true;
        }
        return false;
    }

    public void devolver() {
        copies++;
    }

    public String getTitle() {
        return title;
    }
}
