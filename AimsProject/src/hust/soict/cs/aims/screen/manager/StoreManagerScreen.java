package hust.soict.cs.aims.screen.manager;

import hust.soict.cs.aims.store.Store;
import hust.soict.cs.aims.media.*;
import java.util.ArrayList;
import java.awt.*;

import javax.swing.*;

public class StoreManagerScreen extends JFrame {
    private Store store;

    public StoreManagerScreen(Store store) {
        this.store = store;
        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());
        cp.add(createNorth(), BorderLayout.NORTH);
        cp.add(createCenter(), BorderLayout.CENTER);

        setTitle("Store");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1024, 768);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    JPanel createNorth() {
        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.add(createMenuBar(this, store));
        north.add(createHeader());
        return north;
    }

    static JMenuBar createMenuBar(JFrame current, Store store) {
        JMenu menu = new JMenu("Options");

        JMenuItem viewStore = new JMenuItem("View store");
        viewStore.addActionListener(e -> switchTo(current, () -> new StoreManagerScreen(store)));
        menu.add(viewStore);

        JMenu smUpdateStore = new JMenu("Update Store");
        JMenuItem addBook = new JMenuItem("Add Book");
        addBook.addActionListener(e -> switchTo(current, () -> new AddBookToStoreScreen(store)));
        JMenuItem addCD = new JMenuItem("Add CD");
        addCD.addActionListener(e -> switchTo(current, () -> new AddCompactDiscToStoreScreen(store)));
        JMenuItem addDVD = new JMenuItem("Add DVD");
        addDVD.addActionListener(e -> switchTo(current, () -> new AddDigitalVideoDiscToStoreScreen(store)));
        smUpdateStore.add(addBook);
        smUpdateStore.add(addCD);
        smUpdateStore.add(addDVD);
        menu.add(smUpdateStore);

        JMenuBar menuBar = new JMenuBar();
        menuBar.setLayout(new FlowLayout(FlowLayout.LEFT));
        menuBar.add(menu);

        return menuBar;
    }

    private static void switchTo(JFrame current, Runnable openNext) {
        current.dispose();
        openNext.run();
    }

    JPanel createHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));

        JLabel title = new JLabel("AIMS");
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 50));
        title.setForeground(Color.CYAN);

        header.add(Box.createRigidArea(new Dimension(10, 10)));
        header.add(title);
        header.add(Box.createHorizontalGlue());
        header.add(Box.createRigidArea(new Dimension(10, 10)));

        return header;
    }

    JPanel createCenter() {
        JPanel center = new JPanel();
        center.setLayout(new GridLayout(3, 3, 2, 2));

        ArrayList<Media> mediaInStore = store.getItemsInStore();
        for (int i = 0; i < Math.min(9, mediaInStore.size()); i++) {
            MediaStore cell = new MediaStore(mediaInStore.get(i));
            center.add(cell);
        }

        return center;
    }

    public class MediaStore extends JPanel {
        private Media media;

        public MediaStore(Media media) {
            this.media = media;
            this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

            JLabel title = new JLabel(media.getTitle());
            title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 15));
            title.setAlignmentX(CENTER_ALIGNMENT);

            JLabel cost = new JLabel("" + media.getCost() + " $");
            cost.setAlignmentX(CENTER_ALIGNMENT);

            JPanel container = new JPanel();
            container.setLayout(new FlowLayout(FlowLayout.CENTER));

            if (media instanceof Playable) {
                JButton playButton = new JButton("Play");
                playButton.addActionListener(e -> showPlayDialog());
                container.add(playButton);
            }

            this.add(Box.createVerticalGlue());
            this.add(title);
            this.add(cost);
            this.add(Box.createVerticalGlue());
            this.add(container);

            this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        }

        private void showPlayDialog() {
            Disc disc = (Disc) media;
            String text;
            if (disc.getLength() <= 0) {
                text = disc.getTitle() + " cannot be played (length: " + disc.getLength() + ")";
            } else {
                text = "Playing: " + disc.getTitle() + "\nLength: " + disc.getLength();
            }
            JTextArea area = new JTextArea(text);
            area.setEditable(false);
            area.setFont(new Font(area.getFont().getName(), Font.PLAIN, 18));

            JDialog dialog = new JDialog(StoreManagerScreen.this, "Play", true);
            dialog.add(area);
            dialog.setSize(400, 150);
            dialog.setLocationRelativeTo(StoreManagerScreen.this);
            dialog.setVisible(true);
        }
    }

    public static void main(String[] args){
        Store store = new Store();
        store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        store.addMedia(new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f));
        store.addMedia(new DigitalVideoDisc("Aladdin", "Animation", 18.99f));
        CompactDisc cd = new CompactDisc("Thriller", "Pop", "Michael Jackson", "Quincy Jones", 15.5f);
        cd.addTrack(new Track("Beat It", 258));
        cd.addTrack(new Track("Billie Jean", 294));
        store.addMedia(cd);
        store.addMedia(new Book("Clean Code", "Programming", 30.0f));
        new StoreManagerScreen(store);
    }
}
