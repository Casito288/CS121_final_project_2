public class Book {
    private String title;
    private String author;
    private String ISBN;
    private String series;
    private int publicationYear;

    public Book() {
        this("", "", "", "", 0);
    } // end book

    public Book(String title, String author, String ISBN, String series, int publicationYear) {
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
        this.series = series;
        this.publicationYear = publicationYear;
    } // end book

    public String getTitle() {
        return title;
    } // end getTitle

    public String getAuthor() {
        return author;
    } // end getAuthor

    public String getISBN() {
        return ISBN;
    } // end getISBN

    public String getSeries() {
        return series;
    } // end getSeries

    public int getPublicationYear() {
        return publicationYear;
    } // end getPublicationYear

    public String getBookDetails() {
        String details = "Title: " + title + "\nAuthor: " + author;

        if (!ISBN.isEmpty()) {
            details += "\nISBN: " + ISBN;
        } // end if statement

        if (!series.isEmpty()) {
            details += "\nSeries: " + series;
        } // end if statement

        if (publicationYear > 0) {
            details += "\nPublication year: " + publicationYear;
        } // end if statement

        return details;
    } // end getBookDetails

    public String toString() {
        return title + " by " + author;
    } // end toString
} // end book class
