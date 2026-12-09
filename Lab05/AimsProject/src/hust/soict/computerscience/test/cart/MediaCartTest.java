package hust.soict.computerscience.test.cart;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.*;

public class MediaCartTest {
    public static void main(String[] args) {
        Cart cart = new Cart();

        DigitalVideoDisc dvd = new DigitalVideoDisc(
            "The Lion King", "Animation",
            "Roger Allers", 87, 19.95f);

        CompactDisc cd = new CompactDisc(
            "Greatest Hits", "Music",
            "Director A", "Artist A", 15.0f);

        cd.addTrack(new Track("Song 1", 180));
        cd.addTrack(new Track("Song 2", 240));

        Book book = new Book();
        book.setTitle("Java Programming");
        book.setCategory("Education");
        book.setCost(25.0f);
        book.addAuthor("Author A");

        System.out.println("\n=== TEST 1: Add different media ===");
        cart.addMedia(dvd);
        cart.addMedia(cd);
        cart.addMedia(book);
        cart.printCart();

        System.out.println("\n=== TEST 2: Add duplicate media ===");
        cart.addMedia(dvd);

        System.out.println("\n=== TEST 3: Search by ID ===");
        cart.searchById(book.getId());

        System.out.println("\n=== TEST 4: Search by title ===");
        cart.searchByTitle("Java");

        System.out.println("\n=== TEST 5: Search multiple keywords ===");
        cart.searchByTitle("Lion Java Hits");

        System.out.println("\n=== TEST 6: Remove CD ===");
        cart.removeMedia(cd);
        cart.printCart();

        System.out.println("\n=== TEST 7: Remove non-existing media ===");
        cart.removeMedia(cd);

        System.out.println("\n=== TEST 8: Empty cart ===");
        cart.removeMedia(dvd);
        cart.removeMedia(book);
        cart.printCart();
    }
}
