# CS121 FINAL PROJECT

## Inspired by good reads
```
I am an avid reader and immediatly thought about this as the project I was goind to do when the project came up

This project is a simple CLI based good reads replica.
It will have basic functions such as searching for books, adding and removing books from your TBR's (to be read lists) and already read lists. 
You will also be able to leave star'd and written reviews on the books that you search. 
This project is meant for book lovres if they want to keep a local library of the books they want to read or have already read. 
I will be needing to implement an api to make these searches possible from the CLI to the internet.
```


## mermaid live diagram
```mermaid
classDiagram

class Book {
    - title: String
    - author: String
    - ISBN: String
    - series: String
    - publicationYear: int
    + Book()
    + Book(title, author, ISBN, series, publicationYear)
    + getBookDetails(): String
}

class Review {
    - book: Book
    - rating: int
    - reviewText: String
    + Review()
    + Review(book, rating, reviewText)
    + createReview(): void
    + editReview(): void
    + displayReview(): String
}

class UserLibrary {
    - tbrList: List~Book~
    - readList: List~Book~
    - reviews: List~Review~
    + UserLibrary()
    + addToTBR(book): void
    + removeFromTBR(index): void
    + addToRead(book): void
    + removeFromRead(index): void
    + displayTBR(): void
    + displayRead(): void
    + addReview(review): void
    + displayReviews(): void
}

class BookCatalog {
    - books: List~Book~
    - popularBooks: List~Book~
    + BookCatalog()
    + searchByTitle(title): List~Book~
    + searchByAuthor(author): List~Book~
    + searchByISBN(ISBN): List~Book~
    + searchBySeries(series): List~Book~
    + searchBooks(searchTerm): List~Book~
    + getPopularBooks(): List~Book~
    + displayPopularBooks(): void
}

class Menu {
    - library: UserLibrary
    - catalog: BookCatalog
    + Menu()
    + displayWelcome(): void
    + displayMainMenu(): String
    + searchBookMenu(): void
    + popularBooksMenu(): void
    + tbrMenu(): void
    + readBooksMenu(): void
    + handleUserInput(): void
    + exitProgram(): void
}

Review --> Book
UserLibrary o-- Book
UserLibrary o-- Review
BookCatalog o-- Book
Menu --> UserLibrary
Menu --> BookCatalog
```


## Book::Book()
```
public class Book {
  private String title
  private String author
  private String ISBN
  private String series
  private int publicationYear
  public Book()
  public Book(title, author, ISBN, series, publicationYear)
  public String getBookDetails()
}
```

## Book::Book(title, author, ISBN, series, publicationYear)
```
initialize the title, author, ISBN, series, and publicationYear

```

## String Book::getBookDetails()
```
start the details with the title and author
if the ISBN is not empty
  add the ISBN
if the series is not empty
  add the series
if the publication year is greater than 0
  add the publication year
return details
```

## UserLibrary::UserLibrary()
```

```

## void UserLibrary::addToTBR(book)
```
add the book to the tbrList
print that the book was added to the TBR list
```

## void UserLibrary::removeFromTBR(index)
```
if the index is a valid spot in the tbrList
  remove the book from the tbrList
  print that the book was removed
else
  print invalid book number
```

## void UserLibrary::addToRead(book)
```
add the book to the readList
print that the book was added to the read list
```

## void UserLibrary::removeFromRead(index)
```
if the index is a valid spot in the readList
  remove the book from the readList
  print that the book was removed
else
  print invalid book number
```

## void UserLibrary::displayTBR()
```
print the To Be Read list
if the list is empty
  print no books in this list
else
  loop through every book in the tbrList
    print the number and the book details
```

## void UserLibrary::displayRead()
```
print the Already Read list
if the list is empty
  print no books in this list
else
  loop through every book in the readList
    print the number and the book details
```

## BookCatalog::BookCatalog()
```


```

## List<Book> BookCatalog::search(searchType, searchTerm)
```

```

## List<Book> BookCatalog::searchByTitle(title)
```
search by the title field
```

## List<Book> BookCatalog::searchByAuthor(author)
```
search by the author field
```

## List<Book> BookCatalog::searchByISBN(ISBN)
```
search by the isbn field
```

## List<Book> BookCatalog::searchBySeries(series)
```
search all fields for the series name
```

## List<Book> BookCatalog::searchBooks(searchTerm)
```
search all fields for the search term
```

## List<Book> BookCatalog::getPopularBooks()
```
request the 10 books with the most editions from the api
save them in popularBooks
return popularBooks
```

## void BookCatalog::displayPopularBooks()
```
get the popular books
if the list is empty
  print that no popular books could be loaded
else
  print the popular books
```

## Menu::Menu()
```
  private UserLibrary library
  private BookCatalog catalog
  public Menu()
  public void displayWelcome()
  public String displayMainMenu()
  public void searchBookMenu()
  public void popularBooksMenu()
  public void tbrMenu()
  public void readBooksMenu()
  public void handleUserInput()
  public void exitProgram()
```

## void Menu::displayWelcome()
```
print the title banner
print a short line about what the program does
```

## String Menu::displayMainMenu()
```
print the main menu options
ask the user to choose an option
read the choice as a string
return choice
```

## void Menu::searchBookMenu()
```
print the search types
read the users search type
read the users search
if the search type is a valid choice
  search the catalog
else
  print invalid search option and return
print the results
if there are results
  ask for a book number to add to a list
  if the number is valid
    show the book action menu
  else if the number is not 0
    print invalid book number
```

## void Menu::popularBooksMenu()
```
get the popular books from the catalog
print the books
if there are results
  ask for a book number to add to the TBR list
  if the number is valid
    add the book to the TBR list
  else if the number is not 0
    print invalid book number
```

## void Menu::tbrMenu()
```
print the TBR list
ask for the number of a book to remove
if the number is greater than 0
  remove that book from the TBR list
```

## void Menu::readBooksMenu()
```
print the Already Read list
ask for the number of a book to remove
if the number is greater than 0
  remove that book from the Already Read list
```

## void Menu::handleUserInput()
```
display the welcome message
repeat until the user chooses to exit
  display main menu
  read users choice
  go through user choices
```

## void Menu::exitProgram()
```
stop the menu loop
print goodbye message
```

## Main
```
create a menu
call the menu handleUserInput function
```
`
