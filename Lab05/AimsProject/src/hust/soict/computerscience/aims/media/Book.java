package hust.soict.computerscience.aims.media;

import java.util.ArrayList;

public class Book extends Media {
    private ArrayList<String> authors = new ArrayList<String>();

    public Book() {
        super();
    }

    public void addAuthor(String authorName) {
        if (!authors.contains(authorName)) {
            authors.add(authorName);
        }
    }

    public void removeAuthor(String authorName) {
        if (authors.contains(authorName)) {
            authors.remove(authorName);
        }
    }

    public Book(String title, String category, float cost) {
        super(title, category, cost);
    }

    @Override
    public String toString() {
        return "Book - " + getTitle() + " - " + getCategory()
                + " - Content length: " + getContentLength() + " - Authors: " + authors + ": " + getCost() + " $";
    }

    private String content = "";

    public void setContent(String content) {
        this.content = content;
    }

    public int getContentLength() {
        if (content == null || content.trim().isEmpty()) {
            return 0;
        }

        return content.trim().split("\\s+").length;
    }
}




