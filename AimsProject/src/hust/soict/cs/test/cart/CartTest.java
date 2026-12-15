package hust.soict.cs.test.cart;
import hust.soict.cs.aims.cart.*;
import hust.soict.cs.aims.media.DigitalVideoDisc;

public class CartTest {
    public static void main(String[] args) {
        Cart cart = new Cart();
        DigitalVideoDisc disc1 = new DigitalVideoDisc("The Lion King", "Animation","Roger Allers",87,19.95f);
        cart.addMedia(disc1);
        DigitalVideoDisc disc2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        cart.addMedia(disc2);
        DigitalVideoDisc disc3 = new DigitalVideoDisc("Aladin", "Animation", 18.99f);
        cart.addMedia(disc3);
        cart.print();
    }
}
