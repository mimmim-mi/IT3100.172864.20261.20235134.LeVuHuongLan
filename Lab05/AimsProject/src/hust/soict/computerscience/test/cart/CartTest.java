package hust.soict.computerscience.test.cart;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;

public class CartTest {
    public static void main(String[] args) {
        Cart cart = new Cart();

        DigitalVideoDisc dvd1 = new DigitalVideoDisc(
                "The Lion King", "Animation", "Roger Allers", 87, 19.95f);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc(
                "Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);

        DigitalVideoDisc dvd3 = new DigitalVideoDisc(
                "Aladdin", "Animation", "John Musker", 90, 18.99f);

        cart.addMedia(dvd1);
        cart.addMedia(dvd2);
        cart.addMedia(dvd3);

        System.out.println("\nTEST 1: Print cart");
        cart.printCart();

        System.out.println("\nTEST 2: Search by existing ID");
        cart.searchById(dvd1.getId());

        System.out.println("\nTEST 3: Search by non-existing ID");
        cart.searchById(999);

        System.out.println("\nTEST 4: Search by title");
        cart.searchByTitle("Lion");

        System.out.println("\nTEST 5: Case-insensitive search");
        cart.searchByTitle("LION");

        System.out.println("\nTEST 6: Search by multiple keywords");
        cart.searchByTitle("Lion Star");

        System.out.println("\nTEST 7: Search by non-existing title");
        cart.searchByTitle("Harry Potter");

        System.out.println("\nTEST 8: Search by empty title");
        cart.searchByTitle("");
    }
}


