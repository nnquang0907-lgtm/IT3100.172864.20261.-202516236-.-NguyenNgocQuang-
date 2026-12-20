package hust.soict.cs.aims.screen.manager;

import hust.soict.cs.aims.media.CompactDisc;
import hust.soict.cs.aims.media.Media;
import hust.soict.cs.aims.media.Track;
import hust.soict.cs.aims.store.Store;

import javax.swing.JTextField;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfArtist;
    private JTextField tfDirector;
    private JTextField tfTracks;

    public AddCompactDiscToStoreScreen(Store store) {
        super(store, "Add CD");
    }

    @Override
    protected void addExtraFields() {
        tfArtist = new JTextField(20);
        tfDirector = new JTextField(20);
        tfTracks = new JTextField(20);
        addField("Artist", tfArtist);
        addField("Director", tfDirector);
        addField("Tracks (title:length, ...)", tfTracks);
    }

    @Override
    protected Media createMedia() {
        CompactDisc cd = new CompactDisc(tfTitle.getText(), tfCategory.getText(),
                tfArtist.getText(), tfDirector.getText(), getCost());
        for (String item : tfTracks.getText().split(",")) {
            String[] parts = item.split(":");
            if (parts.length == 2) {
                cd.addTrack(new Track(parts[0].trim(), Integer.parseInt(parts[1].trim())));
            }
        }
        return cd;
    }
}
