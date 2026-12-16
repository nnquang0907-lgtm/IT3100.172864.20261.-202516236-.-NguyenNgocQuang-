package hust.soict.cs.test.media;

import java.util.ArrayList;
import java.util.List;

import hust.soict.cs.aims.media.Book;
import hust.soict.cs.aims.media.CompactDisc;
import hust.soict.cs.aims.media.DigitalVideoDisc;
import hust.soict.cs.aims.media.Media;
import hust.soict.cs.aims.media.Track;

public class PolymorphismTest {
    public static void main(String[] args) {
        List<Media> mediae = new ArrayList<Media>();

        CompactDisc cd = new CompactDisc("Abbey Road", "Rock", "The Beatles", "George Martin", 15.5f);
        cd.addTrack(new Track("Come Together", 259));
        cd.addTrack(new Track("Something", 182));
        cd.addTrack(new Track("Something", 182)); // same title and length: rejected
        DigitalVideoDisc dvd = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        Book book = new Book("Dune", "Novel", 12.5f, "A beginning is a very delicate time");
        book.addAuthor("Frank Herbert");

        mediae.add(cd);
        mediae.add(dvd);
        mediae.add(book);

        for (Media m : mediae) {
            System.out.println(m.toString());
        }

        // equals(): same title -> equal, not a Media -> false
        System.out.println(dvd.equals(new DigitalVideoDisc("Star Wars")));
        System.out.println(dvd.equals("Star Wars"));
    }
}
