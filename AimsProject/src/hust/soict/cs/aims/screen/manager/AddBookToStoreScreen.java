package hust.soict.cs.aims.screen.manager;

import hust.soict.cs.aims.media.Book;
import hust.soict.cs.aims.media.Media;
import hust.soict.cs.aims.store.Store;

import javax.swing.JTextField;

public class AddBookToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfAuthors;
    private JTextField tfContent;

    public AddBookToStoreScreen(Store store) {
        super(store, "Add Book");
    }

    @Override
    protected void addExtraFields() {
        tfAuthors = new JTextField(20);
        tfContent = new JTextField(20);
        addField("Authors (comma separated)", tfAuthors);
        addField("Content", tfContent);
    }

    @Override
    protected Media createMedia() {
        Book book = new Book(tfTitle.getText(), tfCategory.getText(), getCost(), tfContent.getText());
        for (String author : tfAuthors.getText().split(",")) {
            if (!author.isBlank()) book.addAuthor(author.trim());
        }
        return book;
    }
}
