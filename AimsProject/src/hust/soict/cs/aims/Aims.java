package hust.soict.cs.aims;

import java.util.Scanner;

import javax.swing.JOptionPane;

import hust.soict.cs.aims.cart.Cart;
import hust.soict.cs.aims.exception.LimitExceededException;
import hust.soict.cs.aims.exception.PlayerException;
import hust.soict.cs.aims.media.Book;
import hust.soict.cs.aims.media.CompactDisc;
import hust.soict.cs.aims.media.DigitalVideoDisc;
import hust.soict.cs.aims.media.Media;
import hust.soict.cs.aims.media.Playable;
import hust.soict.cs.aims.media.Track;
import hust.soict.cs.aims.store.Store;

public class Aims {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Store store = new Store();
    private static final Cart cart = new Cart();

    public static void main(String[] args) {
        initStore();
        while (true) {
            showMenu();
            switch (readInt()) {
                case 1: viewStore(); break;
                case 2: updateStore(); break;
                case 3: seeCart(); break;
                case 0:
                    System.out.println("Goodbye!");
                    return;
                default: invalidChoice();
            }
        }
    }


    public static void showMenu() {
        System.out.println("AIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3");
    }

    public static void storeMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }
    public static void mediaDetailsMenu(boolean playable) {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        if (playable) System.out.println("2. Play");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: " + (playable ? "0-1-2" : "0-1"));
    }

    public static void updateStoreMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add a media to store");
        System.out.println("2. Remove a media from store");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2");
    }

    public static void cartMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter media in cart");
        System.out.println("2. Sort media in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4-5");
    }

    private static void viewStore() {
        while (true) {
            store.print();
            storeMenu();
            switch (readInt()) {
                case 1: seeMediaDetails(); break;
                case 2: {
                    Media media = askMediaInStore();
                    if (media != null) addToCart(media);
                    break;
                }
                case 3: {
                    Media media = askMediaInStore();
                    if (media != null) play(media);
                    break;
                }
                case 4: seeCart(); break;
                case 0: return;
                default: invalidChoice();
            }
        }
    }

    private static void seeMediaDetails() {
        Media media = askMediaInStore();
        if (media == null) return;
        boolean playable = media instanceof Playable;
        while (true) {
            System.out.println("[ID: " + media.getId() + "] " + media.toString());
            mediaDetailsMenu(playable);
            int choice = readInt();
            if (choice == 0) return;
            if (choice == 1) addToCart(media);
            else if (choice == 2 && playable) play(media);
            else invalidChoice();
        }
    }

    private static void updateStore() {
        while (true) {
            store.print();
            updateStoreMenu();
            switch (readInt()) {
                case 1: addMediaToStore(); break;
                case 2: {
                    Media media = askMediaInStore();
                    if (media != null) store.removeMedia(media);
                    break;
                }
                case 0: return;
                default: invalidChoice();
            }
        }
    }

    private static void addMediaToStore() {
        System.out.println("Choose the type of media: 1. Book  2. CD  3. DVD  0. Back");
        int type = readInt();
        if (type == 0) return;
        if (type < 1 || type > 3) {
            invalidChoice();
            return;
        }
        String title = readText("Title: ");
        if (store.findByTitle(title) != null) {
            System.out.println(title + " is already in the store");
            return;
        }
        String category = readText("Category: ");
        float cost = readCost();
        if (type == 1) {
            System.out.print("Content: ");
            Book book = new Book(title, category, cost, readLine());
            int nbAuthors = readNumber("Number of authors: ");
            for (int i = 1; i <= nbAuthors; i++) {
                book.addAuthor(readText("Author " + i + ": "));
            }
            store.addMedia(book);
        } else if (type == 2) {
            CompactDisc cd = new CompactDisc(title, category, readText("Artist: "), readText("Director: "), cost);
            int nbTracks = readNumber("Number of tracks: ");
            for (int i = 1; i <= nbTracks; i++) {
                cd.addTrack(new Track(readText("Title of track " + i + ": "),
                        readNumber("Length of track " + i + ": ")));
            }
            store.addMedia(cd);
        } else {
            store.addMedia(new DigitalVideoDisc(title, category, readText("Director: "), readNumber("Length: "), cost));
        }
    }
    private static void seeCart() {
        while (true) {
            cart.print();
            cartMenu();
            switch (readInt()) {
                case 1: filterCart(); break;
                case 2: sortCart(); break;
                case 3: {
                    Media media = askMediaInCart();
                    if (media != null) cart.removeMedia(media);
                    break;
                }
                case 4: {
                    Media media = askMediaInCart();
                    if (media != null) play(media);
                    break;
                }
                case 5: placeOrder(); break;
                case 0: return;
                default: invalidChoice();
            }
        }
    }

    private static void filterCart() {
        System.out.println("Filter by: 1. ID  2. Title  0. Back");
        switch (readInt()) {
            case 1: cart.searchByID(readNumber("ID: ")); break;
            case 2: cart.searchByTitle(readText("Title: ")); break;
            case 0: break;
            default: invalidChoice();
        }
    }

    private static void sortCart() {
        System.out.println("Sort by: 1. Title  2. Cost  0. Back");
        switch (readInt()) {
            case 1: cart.sortByTitle(); break;
            case 2: cart.sortByCost(); break;
            case 0: break;
            default: invalidChoice();
        }
    }

    private static void placeOrder() {
        if (cart.isEmpty()) {
            System.out.println("The cart is empty, there is nothing to order");
            return;
        }
        cart.clear();
        System.out.println("An order has been created");
    }

    private static void addToCart(Media media) {
        try {
            boolean added = cart.addMedia(media);
            if (added && media instanceof DigitalVideoDisc) {
                System.out.println("Number of DVDs in the cart: " + cart.countDVDs());
            }
        } catch (LimitExceededException e) {
            System.err.println(e.getMessage());
            JOptionPane.showMessageDialog(null, e.getMessage(), "Cart Limit Exceeded", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void play(Media media) {
        if (media instanceof Playable) {
            try {
                ((Playable) media).play();
            } catch (PlayerException e) {
                System.err.println(e.getMessage());
                System.err.println(e.toString());
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, e.getMessage(), "Illegal Media Length", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            System.out.println(media.getTitle() + " cannot be played, only CDs and DVDs can");
        }
    }


    private static Media askMediaInStore() {
        Media media = store.findByTitle(readText("Enter the title of the media: "));
        if (media == null) System.out.println("There is no media with this title in the store");
        return media;
    }

    private static Media askMediaInCart() {
        Media media = cart.findByTitle(readText("Enter the title of the media: "));
        if (media == null) System.out.println("There is no media with this title in the cart");
        return media;
    }

    private static void invalidChoice() {
        System.out.println("Invalid choice, please try again");
    }

    private static String readLine() {
        if (!scanner.hasNextLine()) {
            System.out.println("End of input");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }
    private static int readInt() {
        try {
            return Integer.parseInt(readLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = readLine();
            if (!text.isEmpty()) return text;
            System.out.println("This field cannot be empty");
        }
    }

    private static int readNumber(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(readLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter an integer");
            }
        }
    }

    private static float readCost() {
        while (true) {
            System.out.print("Cost: ");
            try {
                float cost = Float.parseFloat(readLine());
                if (cost >= 0 && Float.isFinite(cost)) return cost;
            } catch (NumberFormatException e) {
                
            }
            System.out.println("Please enter a cost of 0 or more");
        }
    }

   

    private static void initStore() {
        store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        store.addMedia(new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f));
        store.addMedia(new DigitalVideoDisc("Aladin", "Animation", 18.99f));

        Book book = new Book("Dune", "Novel", 12.5f, "A beginning is a very delicate time");
        book.addAuthor("Frank Herbert");
        store.addMedia(book);

        CompactDisc cd = new CompactDisc("Abbey Road", "Rock", "The Beatles", "George Martin", 15.5f);
        cd.addTrack(new Track("Come Together", 259));
        cd.addTrack(new Track("Something", 182));
        store.addMedia(cd);
    }
}
