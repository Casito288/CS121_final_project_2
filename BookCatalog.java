import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class BookCatalog {
    private List<Book> books;
    private List<Book> popularBooks;
    private HttpClient client;

    public BookCatalog() {
        books = new ArrayList<>();
        popularBooks = new ArrayList<>();
        client = HttpClient.newHttpClient();
    } // end BookCatalog

    public List<Book> searchByTitle(String title) {
        return search("title", title);
    } // end searchByTitle

    public List<Book> searchByAuthor(String author) {
        return search("author", author);
    } // end searchByAuthor

    public List<Book> searchByISBN(String ISBN) {
        return search("isbn", ISBN);
    } // end searchByISBN

    public List<Book> searchBySeries(String series) {
        return search("q", series);
    } // end searchBYSeries

    public List<Book> searchBooks(String searchTerm) {
        return search("q", searchTerm);
    } // ennd searchBooks

    public List<Book> getPopularBooks() {
        popularBooks = requestBooks("q=fiction&sort=editions&limit=10");
        return popularBooks;
    } // end getPopularBooks

    public void displayPopularBooks() {
        List<Book> results = getPopularBooks();

        if (results.isEmpty()) {
            System.out.println("No popular books could be loaded.");
        } else {
            System.out.println("\nPopular Books");
            displayBooks(results);
        } // end if else statement
    } // end displayPopularBooks

    private List<Book> search(String searchType, String searchTerm) {
        String encodedTerm = URLEncoder.encode(searchTerm, StandardCharsets.UTF_8);
        String parameters = searchType + "=" + encodedTerm + "&limit=10";
        books = requestBooks(parameters);
        return books;
    } // end search

    private List<Book> requestBooks(String parameters) {
        List<Book> results = new ArrayList<>();
        String fields = "title,author_name,first_publish_year,isbn,series";
        String url = "https://openlibrary.org/search.json?" + parameters
                + "&fields=" + fields;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent", "Ethan'sMarvelousBookEmporiumCLI/1.0")
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                List<String> documents = getDocumentObjects(response.body());

                for (String document : documents) {
                    String title = getString(document, "title");
                    String author = getFirstArrayValue(document, "author_name");
                    String ISBN = getFirstArrayValue(document, "isbn");
                    String series = getFirstArrayValue(document, "series");
                    int year = getInt(document, "first_publish_year");

                    results.add(new Book(title, author, ISBN, series, year));
                } // end for loop
            } else {
                System.out.println("The book service returned an error. Try again later.");
            } // end if else statement
        } catch (IOException | InterruptedException e) {
            System.out.println("Could not connect to Open Library. Check your internet connection.");
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            } // end if statement
        } // end try-catch

        return results;
    } // end requestBooks

    private List<String> getDocumentObjects(String json) {
        List<String> documents = new ArrayList<>();
        int docsStart = json.indexOf("\"docs\"");

        if (docsStart == -1) {
            return documents;
        } // end if statement

        int arrayStart = json.indexOf('[', docsStart);
        if (arrayStart == -1) {
            return documents;
        } // end if statement

        int objectStart = -1;
        int depth = 0;
        boolean inString = false;
        boolean escaped = false;

        for (int i = arrayStart + 1; i < json.length(); i++) {
            char current = json.charAt(i);

            if (inString) {
                if (escaped) {
                    escaped = false;
                } else if (current == '\\') {
                    escaped = true;
                } else if (current == '"') {
                    inString = false;
                } // end nested if else statement
            } else if (current == '"') {
                inString = true;
            } else if (current == '{') {
                if (depth == 0) {
                    objectStart = i;
                } // end nested if statement
                depth++;
            } else if (current == '}') {
                depth--;
                if (depth == 0 && objectStart >= 0) {
                    documents.add(json.substring(objectStart, i + 1));
                    objectStart = -1;
                } // end nested if statement
            } else if (current == ']' && depth == 0) {
                break;
            } // end if else statement
        } // end for loop

        return documents;
    } // end getDocumentObjects

    private String getString(String json, String field) {
        int start = json.indexOf("\"" + field + "\"");

        if (start == -1) {
            return "";
        } // end if statement

        start = start + field.length() + 2;

        while (start < json.length() && (json.charAt(start) == ':' || Character.isWhitespace(json.charAt(start)))) {
            start++;
        } // end while loop

        if (start >= json.length() || json.charAt(start) != '"') {
            return "";
        } // end if statement

        start++;
        int end = start;

        while (end < json.length() && json.charAt(end) != '"') {
            if (json.charAt(end) == '\\') {
                end++;
            } // end nested if statement
            end++;
        } // end while loop

        if (end >= json.length()) {
            return "";
        } // end if statement

        return cleanJsonString(json.substring(start, end));
    } // end getString

    private String getFirstArrayValue(String json, String field) {
        int start = json.indexOf("\"" + field + "\"");

        if (start == -1) {
            return "";
        } // end if statement

        start = start + field.length() + 2;

        while (start < json.length() && (json.charAt(start) == ':' || Character.isWhitespace(json.charAt(start)))) {
            start++;
        } // end while loop

        if (start >= json.length() || json.charAt(start) != '[') {
            return "";
        } // end if statement

        start++;

        while (start < json.length() && Character.isWhitespace(json.charAt(start))) {
            start++;
        } // end while loop

        if (start >= json.length() || json.charAt(start) != '"') {
            return "";
        } // end if statement

        start++;
        int end = start;

        while (end < json.length() && json.charAt(end) != '"') {
            if (json.charAt(end) == '\\') {
                end++;
            } // end nested if statement
            end++;
        } // end while loop

        if (end >= json.length()) {
            return "";
        } // end if statement

        return cleanJsonString(json.substring(start, end));
    } // end getFirstArrayValue

    private int getInt(String json, String field) {
        int start = json.indexOf("\"" + field + "\"");

        if (start == -1) {
            return 0;
        } // end if statement

        start = start + field.length() + 2;

        while (start < json.length() && (json.charAt(start) == ':' || Character.isWhitespace(json.charAt(start)))) {
            start++;
        } // end while loop

        int end = start;

        while (end < json.length() && Character.isDigit(json.charAt(end))) {
            end++;
        } // end while loop

        if (end == start) {
            return 0;
        } // end if statement

        return Integer.parseInt(json.substring(start, end));
    } // end getInt

    private String cleanJsonString(String value) {
        return value.replace("\\\"", "\"")
                .replace("\\n", " ")
                .replace("\\r", " ")
                .replace("\\t", " ")
                .replace("\\\\", "\\");
    } // end cleanJasonString

    public void displayBooks(List<Book> results) {
        if (results.isEmpty()) {
            System.out.println("No books found.");
        } else {
            for (int i = 0; i < results.size(); i++) {
                System.out.println("\n" + (i + 1) + ".");
                System.out.println(results.get(i).getBookDetails());
            } // end nested for loop
        } // end if else statement
    } // end displayBooks
} // end BookCatalog
