package hust.soict.cs.aims.screen.manager;

import hust.soict.cs.aims.media.Media;
import hust.soict.cs.aims.store.Store;

import java.awt.*;
import javax.swing.*;

public abstract class AddItemToStoreScreen extends JFrame {
    protected Store store;
    protected JTextField tfTitle = new JTextField(20);
    protected JTextField tfCategory = new JTextField(20);
    protected JTextField tfCost = new JTextField(20);
    private JPanel form;

    public AddItemToStoreScreen(Store store, String title) {
        this.store = store;
        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());

        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.add(StoreManagerScreen.createMenuBar(this, store));
        JLabel header = new JLabel(title);
        header.setFont(new Font(header.getFont().getName(), Font.PLAIN, 30));
        header.setAlignmentX(CENTER_ALIGNMENT);
        north.add(header);
        cp.add(north, BorderLayout.NORTH);

        form = new JPanel(new GridLayout(0, 2, 5, 5));
        addField("Title", tfTitle);
        addField("Category", tfCategory);
        addField("Cost", tfCost);
        addExtraFields();
        JPanel center = new JPanel(new FlowLayout(FlowLayout.CENTER));
        center.add(form);
        cp.add(center, BorderLayout.CENTER);

        JButton btnAdd = new JButton("Add");
        btnAdd.addActionListener(e -> {
            Media media = createMedia();
            store.addMedia(media);
            JOptionPane.showMessageDialog(this, media.getTitle() + " has been added to the store");
            dispose();
            new StoreManagerScreen(store);
        });
        JPanel south = new JPanel();
        south.add(btnAdd);
        cp.add(south, BorderLayout.SOUTH);

        setTitle(title);
        setSize(1024, 768);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    protected void addField(String label, JTextField tf) {
        form.add(new JLabel(label));
        form.add(tf);
    }

    protected float getCost() {
        return Float.parseFloat(tfCost.getText().trim());
    }

    protected abstract void addExtraFields();

    protected abstract Media createMedia();
}
