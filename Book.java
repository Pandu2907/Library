import java.io.Serializable;

public class Book implements Serializable {
    private String id;
    private String title;
    private String author;
    private int year;

    public Book(String id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }

    @Override
    public String toString() {
        return id + "," + title + "," + author + "," + year;
    }

    public static Book fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length != 4) return null;
        return new Book(parts[0], parts[1], parts[2], Integer.parseInt(parts[3]));
    }
}
