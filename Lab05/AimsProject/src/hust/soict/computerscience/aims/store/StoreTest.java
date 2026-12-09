package hust.soict.computerscience.aims.store;

import hust.soict.computerscience.aims.media.DigitalVideoDisc;

public class StoreTest {
    public static void main(String[] args) {
        Store store = new Store();

        DigitalVideoDisc dvd1 = new DigitalVideoDisc(
                "The Lion King", "Animation", "Roger Allers", 87, 19.95f);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc(
                "Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);

        DigitalVideoDisc dvd3 = new DigitalVideoDisc(
                "Aladdin", "Animation", "John Musker", 90, 18.99f);

        System.out.println("TEST 1: Add DVDs");
        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(dvd3);

        System.out.println("\nTEST 2: Remove an existing DVD");
        store.removeMedia(dvd2);

        System.out.println("\nTEST 3: Remove a non-existing DVD");
        store.removeMedia(dvd2);

        System.out.println("\nTEST 4: Add the removed DVD again");
        store.addMedia(dvd2);

        System.out.println("\nTEST 5: Remove all DVDs");
        store.removeMedia(dvd1);
        store.removeMedia(dvd2);
        store.removeMedia(dvd3);

        System.out.println("\nTEST 6: Remove from an empty store");
        store.removeMedia(dvd1);
    }
}


