package hust.soict.cs.aims.store;

import java.util.ArrayList;

import hust.soict.cs.aims.media.Media;

public class Store {
    private static final int MAX_ITEMS = 100;
    private ArrayList<Media> itemsInStore = new ArrayList<Media>();

    public void addMedia(Media media) {
        if (itemsInStore.size() >= MAX_ITEMS) {
            System.out.println("The store is full");
            return;
        }
        if (itemsInStore.contains(media)) {
            System.out.println(media.getTitle() + " is already in the store");
            return;
        }
        itemsInStore.add(media);
        System.out.println(media.getTitle() + " has been added to the store");
    }

    public void removeMedia(Media media) {
        if (itemsInStore.remove(media)) {
            System.out.println(media.getTitle() + " has been removed from the store");
        } else {
            System.out.println(media.getTitle() + " is not in the store");
        }
    }

    // Finds the media with exactly this title (ignoring case), or null if there is none
    public Media findByTitle(String title) {
        for (Media media : itemsInStore) {
            if (media.getTitle().equalsIgnoreCase(title)) return media;
        }
        return null;
    }

    public void print() {
        System.out.println("***********************STORE**********************");
        for (int i = 0; i < itemsInStore.size(); i++) {
            Media media = itemsInStore.get(i);
            System.out.println((i + 1) + ". [ID: " + media.getId() + "] " + media.toString());
        }
        System.out.println("***************************************************");
    }
}
