package hust.soict.computerscience.test.media;

import hust.soict.computerscience.aims.media.*;

public class PlayableTest {
    public static void main(String[] args) {

        System.out.println("=== TEST 1: Valid DVD ===");
        DigitalVideoDisc dvd = new DigitalVideoDisc(
            "The Lion King", "Animation",
            "Roger Allers", 87, 19.95f);
        dvd.play();

        System.out.println("\n=== TEST 2: Invalid DVD ===");
        DigitalVideoDisc invalidDVD = new DigitalVideoDisc("Invalid DVD");
        invalidDVD.play();

        System.out.println("\n=== TEST 3: Valid Track ===");
        Track track1 = new Track("Song 1", 180);
        track1.play();

        System.out.println("\n=== TEST 4: Invalid Track ===");
        Track invalidTrack = new Track("Invalid Song", 0);
        invalidTrack.play();

        System.out.println("\n=== TEST 5: Valid CD ===");
        CompactDisc cd = new CompactDisc(
            "Album 1", "Music", "Director A", "Artist A", 15.99f);

        Track track2 = new Track("Song 2", 240);

        cd.addTrack(track1);
        cd.addTrack(track2);
        cd.play();

        System.out.println("\n=== TEST 6: Invalid CD ===");
        cd.addTrack(invalidTrack);
        cd.play();

        System.out.println("\n=== TEST 7: Remove invalid track ===");
        cd.removeTrack(invalidTrack);
        cd.play();

        System.out.println("\n=== TEST 8: Empty CD ===");
        CompactDisc emptyCD = new CompactDisc(
            "Empty Album", "Music", "Director B", "Artist B", 10.0f);
        emptyCD.play();
    }
}
