package hust.soict.computerscience.aims;

import java.util.Scanner;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.store.Store;
import hust.soict.computerscience.aims.media.*;

public class Aims {

    private static Scanner scanner = new Scanner(System.in);
    private static Store store = new Store();
    private static Cart cart = new Cart();

    public static void main(String[] args) {
        initializeStore();

        while (true) {
            showMenu();

            switch (readInt()) {
                case 1:
                    viewStore();
                    break;
                case 2:
                    updateStore();
                    break;
                case 3:
                    viewCart();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option");
            }
        }
    }

    public static void showMenu() {
        System.out.println("\nAIMS:");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3");
    }

    public static void storeMenu() {
        System.out.println("\nOptions:");
        System.out.println("--------------------------------");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }

    public static void mediaDetailsMenu(boolean playable) {
        System.out.println("\nOptions:");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");

        if (playable) {
            System.out.println("2. Play");
        }

        System.out.println("0. Back");
        System.out.println("--------------------------------");
    }

    public static void cartMenu() {
        System.out.println("\nOptions:");
        System.out.println("--------------------------------");
        System.out.println("1. Filter media in cart");
        System.out.println("2. Sort media in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4-5");
    }

    private static void viewStore() {
        while (true) {
            store.printStore();
            storeMenu();

            switch (readInt()) {
                case 1:
                    Media media = selectStoreMedia();

                    if (media != null) {
                        viewMediaDetails(media);
                    }
                    break;

                case 2:
                    addToCart(selectStoreMedia());
                    break;

                case 3:
                    playMedia(selectStoreMedia());
                    break;

                case 4:
                    viewCart();
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }

    private static void viewMediaDetails(Media media) {
        while (true) {
            System.out.println(media);
            mediaDetailsMenu(media instanceof Playable);

            switch (readInt()) {
                case 1:
                    addToCart(media);
                    break;

                case 2:
                    playMedia(media);
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }

    private static void viewCart() {
        while (true) {
            cart.printCart();
            cartMenu();

            switch (readInt()) {
                case 1:
                    filterCart();
                    break;

                case 2:
                    sortCart();
                    break;

                case 3:
                    Media media = selectCartMedia();

                    if (media != null) {
                        cart.removeMedia(media);
                    }
                    break;

                case 4:
                    playMedia(selectCartMedia());
                    break;

                case 5:
                    if (cart.getQuantity() == 0) {
                        System.out.println("The cart is empty");
                    } else {
                        System.out.println("Your order has been created");
                        cart.clearCart();
                    }
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }

    private static void filterCart() {
        System.out.println("1. Filter by ID");
        System.out.println("2. Filter by title");

        switch (readInt()) {
            case 1:
                System.out.print("Enter ID: ");
                cart.searchById(readInt());
                break;

            case 2:
                cart.searchByTitle(readText("Enter title: "));
                break;

            default:
                System.out.println("Invalid option");
        }
    }

    private static void sortCart() {
        System.out.println("1. Sort by title");
        System.out.println("2. Sort by cost");

        switch (readInt()) {
            case 1:
                cart.sortByTitle();
                break;

            case 2:
                cart.sortByCost();
                break;

            default:
                System.out.println("Invalid option");
        }
    }

    private static void updateStore() {
        while (true) {
            System.out.println("\n1. Add media");
            System.out.println("2. Remove media");
            System.out.println("0. Back");

            switch (readInt()) {
                case 1:
                    createMedia();
                    break;

                case 2:
                    store.printStore();
                    Media media = selectStoreMedia();

                    if (media != null) {
                        store.removeMedia(media);
                    }
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }

    private static void createMedia() {
        System.out.println("1. DVD");
        System.out.println("2. CD");
        System.out.println("3. Book");
        System.out.println("0. Back");

        int type = readInt();

        if (type == 0) {
            return;
        }

        if (type < 1 || type > 3) {
            System.out.println("Invalid media type");
            return;
        }

        String title = readText("Enter title: ");
        String category = readText("Enter category: ");

        if (title.trim().isEmpty()) {
            System.out.println("Title cannot be empty");
            return;
        }

        System.out.print("Enter cost: ");
        float cost = readFloat();

        if (cost < 0) {
            System.out.println("Invalid cost");
            return;
        }

        switch (type) {
            case 1:
                String director = readText("Enter director: ");

                System.out.print("Enter length: ");
                int length = readInt();

                store.addMedia(new DigitalVideoDisc(
                    title, category, director, length, cost));
                break;

            case 2:
                String cdDirector = readText("Enter director: ");
                String artist = readText("Enter artist: ");

                CompactDisc cd = new CompactDisc(
                    title, category, cdDirector, artist, cost);

                System.out.print("Enter number of tracks: ");
                int numberOfTracks = readInt();

                for (int i = 0; i < numberOfTracks; i++) {
                    String trackTitle = readText("Enter track title: ");

                    System.out.print("Enter track length: ");
                    int trackLength = readInt();

                    cd.addTrack(new Track(trackTitle, trackLength));
                }

                store.addMedia(cd);
                break;

            case 3:
                Book book = new Book(title, category, cost);

                System.out.print("Enter number of authors: ");
                int numberOfAuthors = readInt();

                for (int i = 0; i < numberOfAuthors; i++) {
                    book.addAuthor(readText("Enter author name: "));
                }

                book.setContent(readText("Enter book content: "));
                store.addMedia(book);
                break;
        }
    }

    private static Media selectStoreMedia() {
        String title = readText("Enter media title: ");
        Media media = store.findByTitle(title);

        if (media == null) {
            System.out.println("Media not found in the store");
        }

        return media;
    }

    private static Media selectCartMedia() {
        String title = readText("Enter media title: ");
        Media media = cart.findByTitle(title);

        if (media == null) {
            System.out.println("Media not found in the cart");
        }

        return media;
    }

    private static void addToCart(Media media) {
        if (media != null) {
            cart.addMedia(media);
            System.out.println("Number of items in cart: "
                + cart.getQuantity());
        }
    }

    private static void playMedia(Media media) {
        if (media instanceof Playable) {
            ((Playable) media).play();
        } else if (media != null) {
            System.out.println("This media cannot be played");
        }
    }

    private static String readText(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid integer: ");
            }
        }
    }

    private static float readFloat() {
        while (true) {
            try {
                float value = Float.parseFloat(scanner.nextLine().trim());

                if (Float.isFinite(value)) {
                    return value;
                }
            } catch (NumberFormatException e) {
            }

            System.out.print("Enter a valid number: ");
        }
    }

    private static void initializeStore() {
        store.addMedia(new DigitalVideoDisc(
            "The Lion King", "Animation",
            "Roger Allers", 87, 19.95f));

        store.addMedia(new DigitalVideoDisc(
            "Star Wars", "Science Fiction",
            "George Lucas", 124, 24.95f));

        CompactDisc cd = new CompactDisc(
            "Greatest Hits", "Music",
            "Director A", "Artist A", 15.0f);

        cd.addTrack(new Track("Song 1", 180));
        cd.addTrack(new Track("Song 2", 240));

        store.addMedia(cd);

        Book book = new Book(
            "Java Programming", "Education", 25.0f);

        book.addAuthor("Author A");
        book.setContent("Introduction to object oriented programming");

        store.addMedia(book);
    }
}
