package hust.soict.cs.aims.media;

import java.util.ArrayList;
import java.util.List;

import hust.soict.cs.aims.exception.PlayerException;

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
    public void play() throws PlayerException {
        if (this.getLength() > 0) {
            System.out.println("Playing CD: " + this.getTitle());
            System.out.println("CD length: " + this.getLength());
            for (Track nextTrack : tracks) {
                try {
                    nextTrack.play();
                } catch (PlayerException e) {
                    throw e;
                }
            }
        } else {
            System.err.println("ERROR: CD length is non-positive!");
            throw new PlayerException("ERROR: CD length is non-positive!");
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
