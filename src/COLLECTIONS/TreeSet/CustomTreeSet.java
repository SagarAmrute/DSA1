package COLLECTIONS.TreeSet;

public class CustomTreeSet implements Comparable<CustomTreeSet> {

    private String bookName;
    private String authorName;
    private int bookPrice;


    public CustomTreeSet(int bookPrice, String authorName, String bookName) {
        this.bookPrice = bookPrice;
        this.authorName = authorName;
        this.bookName = bookName;
    }

    @Override
    public int compareTo(CustomTreeSet o) {
        return this.bookPrice - o.bookPrice;
    }

    @Override
    public String toString() {
        return "Book{" +
                "bookName='" + bookName +
                ", authorName='" + authorName +
                ", bookPrice=" + bookPrice +
                '}';
    }
}
