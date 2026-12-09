package hust.soict.computerscience.aims.store;

import java.util.ArrayList;
import hust.soict.computerscience.aims.media.Media;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<Media>();

    public void addMedia(Media media) {
        if (!itemsInStore.contains(media)) {
            itemsInStore.add(media);
            System.out.println("The media has been added to the store");
        } else {
            System.out.println("The media already exists in the store");
        }
    }

    public void removeMedia(Media media) {
        if (itemsInStore.contains(media)) {
            itemsInStore.remove(media);
            System.out.println("The media has been removed from the store");
        } else {
            System.out.println("The media was not found in the store");
        }
    }

    public Media findByTitle(String title) {
        for (Media media : itemsInStore) {
            if (media.getTitle().equalsIgnoreCase(title)) {
                return media;
            }
        }
        return null;
    }

    public void printStore() {
        System.out.println("**************** STORE ****************");

        for (int i = 0; i < itemsInStore.size(); i++) {
            System.out.println((i + 1) + ". " + itemsInStore.get(i));
        }

        if (itemsInStore.isEmpty()) {
            System.out.println("The store is empty");
        }

        System.out.println("***************************************");
    }
}

