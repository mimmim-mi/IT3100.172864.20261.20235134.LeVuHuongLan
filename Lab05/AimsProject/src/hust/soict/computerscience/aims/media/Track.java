package hust.soict.computerscience.aims.media;

public class Track implements Playable {
    private String title;
    private int length;

    public Track(String title, int length) {
        this.title = title;
        this.length = length;
    }

    public String getTitle() {
        return title;
    }

    public int getLength() {
        return length;
    }

    @Override
    public void play() {
        if (getLength() <= 0) {
            System.out.println("Cannot play track: " + getTitle());
            return;
        }

        System.out.println("Playing track: " + getTitle());
        System.out.println("Track length: " + getLength());
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Track)) {
            return false;
        }

        Track other = (Track) obj;

        return java.util.Objects.equals(title, other.title)
                && length == other.length;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(title, length);
    }

    @Override
    public String toString() {
        return title + " (" + length + ")";
    }
}



