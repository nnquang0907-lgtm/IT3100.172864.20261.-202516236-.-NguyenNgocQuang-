package hust.soict.cs.test.cart;

import hust.soict.cs.aims.cart.Cart;
import hust.soict.cs.aims.exception.LimitExceededException;
import hust.soict.cs.aims.media.Book;
import hust.soict.cs.aims.media.DigitalVideoDisc;

public class CartTest {
    public static void main(String[] args) {
        //Create a new cart
        Cart cart = new Cart();

        //Create new media objects and add them to the cart
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladin", "Animation", 18.99f);
        Book book = new Book("King Lear", "Drama", 19.95f);
        try {
            cart.addMedia(dvd1);
            cart.addMedia(dvd2, dvd3, book);
            cart.addMedia(new DigitalVideoDisc("Aladin")); // same title: rejected
        } catch (LimitExceededException e) {
            System.err.println(e.getMessage());
        }

        //Test the print method
        cart.print();

        //Test the search methods
        System.out.println("Search by ID " + dvd2.getId() + ":");
        cart.searchByID(dvd2.getId());
        System.out.println("Search by ID 1:");
        cart.searchByID(1);
        System.out.println("Search by title \"king\":");
        cart.searchByTitle("king");
        System.out.println("Search by title \"Titanic\":");
        cart.searchByTitle("Titanic");

        //Test the sort methods
        System.out.println("Sort by title:");
        cart.sortByTitle();
        cart.print();
        System.out.println("Sort by cost:");
        cart.sortByCost();
        cart.print();

        //Test the remove method
        cart.removeMedia(dvd2);
        cart.removeMedia(dvd2);
        cart.print();
    }
}
