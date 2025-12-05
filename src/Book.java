import java.util.Arrays;
import java.util.Calendar;

public class Book {
    private String bookId;
    private String title;
    private String author;
    private String category;
    private int publicationYear;
    private boolean isAvailable;
    private int totalCopies;
    private int availableCopies;

    private static int totalBooks = 0;

    private static final List<String> VALID_CATEGORIES = Arrays.asList("Fiction", "Non-Fiction", "Science", "Technology", "History");

    public Book() {
        generateBookId();
    }

    public Book(String title, String author, String category, int publicationYear, int totalCopies){
        setTitle(title);
        setAuthor(author);
        setCategory(category);
        setPublicationYear(publicationYear);
        setTotalCopies(totalCopies);

        this.availableCopies = totalCopies;
        this.isAvailable = (availableCopies > 0);

        generateBookId();
    }

    private void generateBookId() {
        totalBooks++;
        this.bookId = String.format("BK%03d", totalBooks);
    }

    public void displayBookInfo() {
        System.out.println("ID Buku       : " + bookId);
        System.out.println("Judul         : " + title);
        System.out.println("Penulis       : " + author);
        System.out.println("Kategori      : " + category);
        System.out.println("Tahun Terbit  : " + publicationYear);
        System.out.println("Total Salinan : " + totalCopies);
        System.out.println("Tersedia      : " + availableCopies);
        System.out.println("Status        : " + getAvailabilityStatus());
    }

    public boolean borrowBook(){
        if (availableCopies > 0) {
            availableCopies--;
            isAvailable = availableCopies > 0;
            return true;
        }
        return false;
    }

    public void returnBook(){
        if(availableCopies < totalCopies){
            availableCopies++;
            isAvailable = true;
        }
    }

    public int getBookAge(){
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        return currentYear - publicationYear;
    }

    public boolean isNewRelease(){
        return getBookAge() <= 2;
    }

    public String getAvailabilityStatus() {
        if (availableCopies > 5) {
            return "Banyak Tersedia";
        } else if (availableCopies >= 1) {
            return "Terbatas";
        } else {
            return "Tidak Tersedia";
        }
    }

    public static int getTotalBooks(){
        return totalBooks;
    }

    public String getBookId(){
        return bookId;
    }

    public String getTitle(){
        return title;
    }


}
