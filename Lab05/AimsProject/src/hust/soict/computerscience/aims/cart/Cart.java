package hust.soict.computerscience.aims.cart;

import java.util.ArrayList;
import hust.soict.computerscience.aims.media.Media;

public class Cart {
    public static final int MAXIMUM_NUMBERS_ORDERED = 20;

    private ArrayList<Media> itemsOrdered = new ArrayList<Media>();

    public void addMedia(Media media) {
        if (itemsOrdered.contains(media)) {
            System.out.println("The media already exists in the cart");
        } else if (itemsOrdered.size() >= MAXIMUM_NUMBERS_ORDERED) {
            System.out.println("The cart is full");
        } else {
            itemsOrdered.add(media);
            System.out.println("The media has been added");

            if (media instanceof hust.soict.computerscience.aims.media.DigitalVideoDisc) {
                int dvdCount = 0;
                for (Media item : itemsOrdered) {
                    if (item instanceof hust.soict.computerscience.aims.media.DigitalVideoDisc) {
                        dvdCount++;
                    }
                }
                System.out.println("Number of DVDs in cart: " + dvdCount);
            }
        }
    }

    public void removeMedia(Media media) {
        if (itemsOrdered.contains(media)) {
            itemsOrdered.remove(media);
            System.out.println("The media has been removed");
        } else {
            System.out.println("The media was not found in the cart");
        }
    }

    public float totalCost() {
        float total = 0;

        for (Media media : itemsOrdered) {
            total += media.getCost();
        }

        return total;
    }

    public void printCart() {
        System.out.println("***********************CART***********************");
        System.out.println("Ordered Items:");

        for (int i = 0; i < itemsOrdered.size(); i++) {
            System.out.println((i + 1) + ". " + itemsOrdered.get(i));
        }

        System.out.printf("Total cost: %.2f%n", totalCost());
        System.out.println("***************************************************");
    }

    public void searchById(int id) {
        for (Media media : itemsOrdered) {
            if (media.getId() == id) {
                System.out.println(media);
                return;
            }
        }

        System.out.println("No media found with ID: " + id);
    }

    public void searchByTitle(String title) {
        boolean found = false;

        if (title != null && !title.trim().isEmpty()) {
            String[] keywords = title.toLowerCase().trim().split("\\s+");

            for (Media media : itemsOrdered) {
                if (media.getTitle() == null) {
                    continue;
                }

                String[] words = media.getTitle().toLowerCase().trim().split("\\s+");
                boolean matched = false;

                for (String keyword : keywords) {
                    for (String word : words) {
                        if (word.equals(keyword)) {
                            matched = true;
                            break;
                        }
                    }

                    if (matched) {
                        break;
                    }
                }

                if (matched) {
                    System.out.println(media);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No media found with title: " + title);
        }
    }

    public void sortByTitle() {
        java.util.Collections.sort(
            itemsOrdered, Media.COMPARE_BY_TITLE_COST);
    }

    public void sortByCost() {
        java.util.Collections.sort(
            itemsOrdered, Media.COMPARE_BY_COST_TITLE);
    }

    public Media findByTitle(String title) {
        for (Media media : itemsOrdered) {
            if (media.getTitle().equalsIgnoreCase(title)) {
                return media;
            }
        }
        return null;
    }

    public int getQuantity() {
        return itemsOrdered.size();
    }

    public void clearCart() {
        itemsOrdered.clear();
    }
}



