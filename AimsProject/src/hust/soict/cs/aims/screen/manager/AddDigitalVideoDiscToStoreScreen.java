package hust.soict.cs.aims.screen.manager;

import hust.soict.cs.aims.media.DigitalVideoDisc;
import hust.soict.cs.aims.media.Media;
import hust.soict.cs.aims.store.Store;

import javax.swing.JTextField;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfDirector;
    private JTextField tfLength;

    public AddDigitalVideoDiscToStoreScreen(Store store) {
        super(store, "Add DVD");
    }

    @Override
    protected void addExtraFields() {
        tfDirector = new JTextField(20);
        tfLength = new JTextField(20);
        addField("Director", tfDirector);
        addField("Length", tfLength);
    }

    @Override
    protected Media createMedia() {
        return new DigitalVideoDisc(tfTitle.getText(), tfCategory.getText(), tfDirector.getText(),
                Integer.parseInt(tfLength.getText().trim()), getCost());
    }
}
