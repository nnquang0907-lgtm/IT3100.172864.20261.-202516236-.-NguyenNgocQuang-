package hust.soict.cs.test.store;

import hust.soict.cs.aims.media.*;
import hust.soict.cs.aims.store.Store;

public class StoreTest {
    public static void main(String[] args) {
        Store store = new Store();
        DigitalVideoDisc disc1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        store.addMedia(disc1);
        DigitalVideoDisc disc2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        store.addMedia(disc2);
        DigitalVideoDisc disc3 = new DigitalVideoDisc("Aladin", "Animation", 18.99f);
        store.addMedia(disc3);
        Book book1 = new Book("Jujutsu Kaisen", "Manga", 10f);
        store.addMedia(book1);
        store.print();
        store.removeMedia(disc2);
        store.print();
    }
}
