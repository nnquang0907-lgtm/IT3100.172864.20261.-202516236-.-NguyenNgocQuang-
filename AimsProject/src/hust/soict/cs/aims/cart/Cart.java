package hust.soict.cs.aims.cart;

import java.util.ArrayList;

import hust.soict.cs.aims.media.DigitalVideoDisc;
import hust.soict.cs.aims.media.Media;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;    
    private ArrayList<Media> itemsOrdered = new ArrayList<Media>();
    
    public void addMedia(Media media){
        if(!itemsOrdered.contains(media)) itemsOrdered.add(media);
    }

    public void removeMedia(Media media){
        if(itemsOrdered.contains(media)) itemsOrdered.remove(media);
    }
    public float totalCost() {
        float sum = 0;
        for (int i = 0; i < itemsOrdered.size(); i++) {
            sum += itemsOrdered.get(i).getCost();
        }
        return sum;
    }

    public void displayOrdered() {
        System.out.println("The list of disc ordered is: ");
        for (int i = 0; i < itemsOrdered.size(); i++) {
            System.out.println((i + 1) + ". " + itemsOrdered.get(i).getTitle() + " - " + itemsOrdered.get(i).getCost());
        }
    }

    public void addMedia(DigitalVideoDisc... dvdList) {
        for (DigitalVideoDisc disc : dvdList)
            addMedia(disc);
    }

    // public void addDigitalVideoDisc(DigitalVideoDisc[] dvdList){
    // for (int i=0; i<dvdList.length; i++){
    // if (qtyOrdered >= MAX_NUMBERS_ORDERED - 1){
    // System.out.println("The cart is almost fully");
    // return;
    // }
    // itemsOrdered[qtyOrdered++] = dvdList[i];
    // System.out.println("The " + dvdList[i].getTitle() +" disc has been added ");
    // }
    // }

    public void print() {
        System.out.println("***********************CART***********************");
        System.out.println("Ordered Items:");
        for (int i = 0; i < itemsOrdered.size(); i++) {
            System.out.println((i + 1) + ". " + itemsOrdered.get(i).toString());
        }
        System.out.println("Total Cost: " + this.totalCost());
        System.out.println("***************************************************");
    }

    public void searchByID(int id) {
        boolean found = false;
        for (int i = 0; i < itemsOrdered.size(); i++) {
            if (itemsOrdered.get(i).getId() == id) {
                System.out.println(itemsOrdered.get(i).toString());
                found = true;
            }
        }
        if (!found)
            System.out.println("No match is found");
    }

    public void searchByTitle(String title) {
        for (int i = 0; i < itemsOrdered.size(); i++) {
            if (itemsOrdered.get(i).isMatch(title)) {
                System.out.println(itemsOrdered.get(i));
                return;
            }
        }
        System.out.println("No match is found");
        return;
    }
}
