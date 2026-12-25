package hust.soict.cs.aims.media;

import java.util.Comparator;
import java.util.Objects;

public abstract class Media implements Comparable<Media> {
    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();

    private static int nbMedia = 0;

    private int id;
    private String title;
    private String category;
    private float cost;

    public Media(String title, String category, float cost) {
        nbMedia++;
        this.id = 2026000 + nbMedia;
        this.title = title;
        this.category = category;
        this.cost = cost;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public float getCost() {
        return cost;
    }

    public void setTitle(String title) {
        this.title = title;
    }

   
    public boolean isMatch(String title) {
        if (this.title == null || title == null) return false;
        String lowerTitle = this.title.toLowerCase();
        for (String word : title.trim().toLowerCase().split("\\s+")) {
            if (!word.isEmpty() && lowerTitle.contains(word)) return true;
        }
        return false;
    }

   
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Media)) return false;
        Media other = (Media) obj;
        return Objects.equals(this.title, other.title)
                && Float.compare(this.cost, other.cost) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, cost);
    }

    @Override
    public int compareTo(Media other) {
        if (other == null) {
            throw new NullPointerException("Cannot compare Media with null");
        }
        int titleComparison;
        if (this.title == null && other.title == null) {
            titleComparison = 0;
        } else if (this.title == null) {
            titleComparison = -1;
        } else if (other.title == null) {
            titleComparison = 1;
        } else {
            titleComparison = this.title.compareTo(other.title);
        }
        if (titleComparison != 0) {
            return titleComparison;
        }
        return Float.compare(this.cost, other.cost);
    }
}
