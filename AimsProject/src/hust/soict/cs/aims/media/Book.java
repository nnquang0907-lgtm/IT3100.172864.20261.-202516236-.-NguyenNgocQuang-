package hust.soict.cs.aims.media;

import java.util.ArrayList;
import java.util.List;

public class Book extends Media {

    private List<String> authors = new ArrayList<String>();
    private String content;

    public Book(String title, String category, float cost) {
        this(title, category, cost, "");
    }

    public Book(String title, String category, float cost, String content) {
        super(title, category, cost);
        this.content = content;
    }

    public void addAuthor(String authorName) {
        if (!authors.contains(authorName)) {
            authors.add(authorName);
        }
    }

    public void removeAuthor(String authorName) {
        if (authors.contains(authorName)) {
            authors.remove(authorName);
        }
    }

    public int getContentLength() {
        if (content == null || content.isBlank()) return 0;
        return content.trim().split("\\s+").length;
    }

    @Override
    public String toString() {
        return "Book - " + getTitle() + " - " + getCategory() + " - " + String.join(", ", authors) + " - "
                + getContentLength() + " tokens: " + getCost() + " $";
    }
}
