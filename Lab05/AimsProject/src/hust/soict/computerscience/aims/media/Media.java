package hust.soict.computerscience.aims.media;

public abstract class Media {
    private static int nbMedia = 0;

    private int id;
    private String title;
    private String category;
    private float cost;

    public Media() {
        this.id = ++nbMedia;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public float getCost() {
        return cost;
    }

    public void setCost(float cost) {
        this.cost = cost;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Media)) {
            return false;
        }

        Media other = (Media) obj;
        return java.util.Objects.equals(getTitle(), other.getTitle());
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hashCode(getTitle());
    }

    public Media(String title, String category, float cost) {
        this();
        this.title = title;
        this.category = category;
        this.cost = cost;
    }

    public static final java.util.Comparator<Media> COMPARE_BY_TITLE_COST =
            new MediaComparatorByTitleCost();

    public static final java.util.Comparator<Media> COMPARE_BY_COST_TITLE =
            new MediaComparatorByCostTitle();
}



