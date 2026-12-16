package hust.soict.cs.aims.media;

import java.util.ArrayList;
import java.util.List;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private List<Track> tracks = new ArrayList<Track>();

    public CompactDisc(String title, String category, String artist, String director, float cost) {
        super(title, category, director, 0, cost);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void addTrack(Track track) {
        if (tracks.contains(track)) {
            System.out.println("The track " + track.getTitle() + " is already in the CD " + getTitle());
            return;
        }
        tracks.add(track);
        System.out.println("The track " + track.getTitle() + " has been added to the CD " + getTitle());
    }

    public void removeTrack(Track track) {
        if (tracks.remove(track)) {
            System.out.println("The track " + track.getTitle() + " has been removed from the CD " + getTitle());
        } else {
            System.out.println("The track " + track.getTitle() + " is not in the CD " + getTitle());
        }
    }

    @Override
    public int getLength() {
        int sum = 0;
        for (Track track : tracks) {
            sum += track.getLength();
        }
        return sum;
    }

    @Override
    public void play() {
        if (tracks.isEmpty()) {
            System.out.println("The CD " + getTitle() + " cannot be played (it has no tracks)");
            return;
        }
        for (Track track : tracks) {
            if (track.getLength() <= 0) {
                System.out.println("The CD " + getTitle() + " cannot be played because of the track "
                        + track.getTitle() + " (length: " + track.getLength() + ")");
                return;
            }
        }
        System.out.println("Playing CD: " + getTitle());
        System.out.println("CD length: " + getLength());
        for (Track track : tracks) {
            track.play();
        }
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("CD - " + getTitle() + " - " + getCategory() + " - " + artist
                + " - " + getDirector() + " - " + getLength() + ": " + getCost() + " $");
        for (Track track : tracks) {
            result.append("\n      ").append(track);
        }
        return result.toString();
    }
}
