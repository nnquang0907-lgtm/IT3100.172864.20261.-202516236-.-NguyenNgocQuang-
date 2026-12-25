package hust.soict.cs.test.screen.customer.store;

import hust.soict.cs.aims.cart.Cart;
import hust.soict.cs.aims.exception.LimitExceededException;
import hust.soict.cs.aims.media.Book;
import hust.soict.cs.aims.media.CompactDisc;
import hust.soict.cs.aims.media.DigitalVideoDisc;
import hust.soict.cs.aims.media.Track;
import hust.soict.cs.aims.screen.customer.controller.ViewStoreController;
import hust.soict.cs.aims.store.Store;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TestViewStoreScreen extends Application {
    private static Store store;
    private static Cart cart;

    @Override
    public void start(Stage primaryStage) throws Exception {
        final String STORE_FXML_FILE_PATH = "/hust/soict/cs/aims/screen/customer/view/Store.fxml";
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(STORE_FXML_FILE_PATH));
        ViewStoreController viewStoreController = new ViewStoreController(store, cart);
        fxmlLoader.setController(viewStoreController);
        Parent root = fxmlLoader.load();

        primaryStage.setTitle("Store");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) {
        store = new Store();
        cart = new Cart();
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladdin", "Animation", 18.99f);
        CompactDisc cd1 = new CompactDisc("Thriller", "Pop", "Michael Jackson", "Quincy Jones", 15.5f);
        cd1.addTrack(new Track("Beat It", 258));
        cd1.addTrack(new Track("Billie Jean", 294));
        Book book1 = new Book("Clean Code", "Programming", 30.0f);
        Book book2 = new Book("Design Patterns", "Programming", 42.5f);
        DigitalVideoDisc dvd4 = new DigitalVideoDisc("Inception", "Sci-Fi", "Christopher Nolan", 148, 21.0f);
        DigitalVideoDisc dvd5 = new DigitalVideoDisc("Interstellar", "Sci-Fi", "Christopher Nolan", 169, 23.5f);
        Book book3 = new Book("Effective Java", "Programming", 35.0f);

        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(dvd3);
        store.addMedia(cd1);
        store.addMedia(book1);
        store.addMedia(book2);
        store.addMedia(dvd4);
        store.addMedia(dvd5);
        store.addMedia(book3);

        try {
            cart.addMedia(dvd1);
            cart.addMedia(cd1);
            cart.addMedia(book1);
        } catch (LimitExceededException e) {
            System.err.println(e.getMessage());
        }

        launch(args);
    }
}
