package hust.soict.cs.aims.media;

import java.util.List;
import java.util.ArrayList;

public class Book extends Media {

    private List<String> authors = new ArrayList<String>();

    public Book() {

    }

    public List<String> getAuthors() {
        return authors;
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

}