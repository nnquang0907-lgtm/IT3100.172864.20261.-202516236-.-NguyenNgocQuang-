package hust.soict.cs.aims.media;

public class DigitalVideoDisc extends Disc implements Playable {
    private static int nbDigitalVideoDisc = 0;
   
    public void setDirector(String director) {
        this.director = director;
    }
    public DigitalVideoDisc(String title){
        this.title = title;
        nbDigitalVideoDisc ++;
        this.id = 2026000 + nbDigitalVideoDisc;
    }
    public  DigitalVideoDisc( String title,String category, float cost){
        this.category = category;
        this.title = title;
        this.cost = cost;
        nbDigitalVideoDisc ++;
        this.id = 2026000 + nbDigitalVideoDisc;
    }
    public  DigitalVideoDisc(String director, String category, String title, float cost){
        this.director = director;
        this.category = category;
        this.title = title;
        this.cost = cost;
        nbDigitalVideoDisc ++;
        this.id = 2026000 + nbDigitalVideoDisc;
    }
    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        this.title = title;
        this.category = category;
        this.director = director;
        this.length = length;
        this.cost = cost;
        nbDigitalVideoDisc ++;
        this.id = 2026000 + nbDigitalVideoDisc;
    }
    @Override
    public String toString(){
        return "DVD - " + title + " - " + category + " - " + director + " - " + length + 
               ": " + cost + "$";
    }
    @Override
    public void play(){
        System.out.println("Playing DVD " + this.getTitle());
        System.out.println("DVD length: " + this.getLength());
    }
}
