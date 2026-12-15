package hust.soict.cs.aims.store;

import hust.soict.cs.aims.media.*;
import java.util.ArrayList;

public class Store {
    private int MAX_ITEMS = 100;
    private ArrayList<Media> itemsInStore = new ArrayList<Media>();

    public void addMedia(Media media) {
        if(itemsInStore.size() >= MAX_ITEMS) return;
        if (!itemsInStore.contains(media))
            itemsInStore.add(media);
    }

    public void removeMedia(Media media) {
        if (itemsInStore.contains(media))
            itemsInStore.remove(media);
    }

    public void print() {
        for (int i = 0; i < itemsInStore.size(); i++) {
            System.out.println((i + 1) + ". " + itemsInStore.get(i).toString());
        }
    }
}
