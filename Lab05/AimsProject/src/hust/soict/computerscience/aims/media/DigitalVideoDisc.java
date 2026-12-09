package hust.soict.computerscience.aims.media;

public class DigitalVideoDisc extends Disc implements Playable {

    public DigitalVideoDisc(String title) {
        super(title, null, 0, null, 0);
    }

    public DigitalVideoDisc(String category, String title, float cost) {
        super(title, category, cost, null, 0);
    }

    public DigitalVideoDisc(String director, String category,
                            String title, float cost) {
        super(title, category, cost, director, 0);
    }

    public DigitalVideoDisc(String title, String category,
                            String director, int length, float cost) {
        super(title, category, cost, director, length);
    }

    @Override
    public String toString() {
        return "DVD - " + getTitle() + " - " + getCategory() + " - "
                + getDirector() + " - " + getLength() + ": "
                + getCost() + " $";
    }

    public boolean isMatch(String title) {
        if (title == null || title.trim().isEmpty() || getTitle() == null) {
            return false;
        }

        String[] keywords = title.toLowerCase().trim().split("\\s+");
        String[] words = getTitle().toLowerCase().trim().split("\\s+");

        for (String keyword : keywords) {
            for (String word : words) {
                if (word.equals(keyword)) {
                    return true;
                }
            }
        }

        return false;
    }

    @Override
    public void play() {
        if (getLength() <= 0) {
            System.out.println("Cannot play DVD: " + getTitle());
            return;
        }

        System.out.println("Playing DVD: " + getTitle());
        System.out.println("DVD length: " + getLength());
    }
}


