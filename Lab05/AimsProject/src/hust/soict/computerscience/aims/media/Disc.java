package hust.soict.computerscience.aims.media;

public class Disc extends Media {
    private int length;
    private String director;

    public Disc() {
        super();
    }

    public Disc(String director) {
        super();
        this.director = director;
    }

    public Disc(String director, int length) {
        super();
        this.director = director;
        this.length = length;
    }

    public int getLength() {
        return length;
    }

    public String getDirector() {
        return director;
    }

    public Disc(String title, String category, float cost,
                String director, int length) {
        super(title, category, cost);
        this.director = director;
        this.length = length;
    }
}

