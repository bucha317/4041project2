import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BookAlgo {
  private List<Book> books;
  private List<Book> unShelvedBooks;
  private int[] subProblemMatrix;
  private int[] subProblemMatrixBooksPlaced;
  private int shelfWidth;
  private Bookshelf bookshelf;

  public BookAlgo(List<Book> books, int shelfWidth) {
    Collections.sort(books); //Sorts list of books by author name //TODO maybe make own method that is more complicated and keeps order of author's appearnace?
    this.shelfWidth = shelfWidth;
    this.books = new ArrayList<Book>(books.size());
    unShelvedBooks = new ArrayList<Book>();

    removeNotValidBooks(books, shelfWidth);
    subProblemMatrix = new int[this.books.size()];
    subProblemMatrixBooksPlaced = new int[this.books.size()];
    int heightUsed = solve();
    System.out.println("Height of chosen order: " + heightUsed);
    bookshelf = makeBookshelf();
    System.out.println(bookshelf);
  }

  static void main() {
    //TODO make a main method elsehwere that makes random books
    List<Book> books = new ArrayList<Book>(5);
    books.add(new Book("4", "a", 1,1));
    books.add(new Book("1", "a", 3,1));
    books.add(new Book("2", "a", 4,1));
    books.add(new Book("3", "a", 1,1));
    new BookAlgo(books, 2);
  }

  private void removeNotValidBooks(List<Book> books, int shelfWidth) {
    for (Book book : books) {
      if(0 < book.getWidth() && book.getWidth() <= shelfWidth && 0 < book.getHeight()) {
        this.books.add(book);
        System.out.println(book);
      }
      else{
        unShelvedBooks.add(book);
      }
    }
  }

  public int solve() {
    for (int i = 0; i < subProblemMatrix.length; i++) {
      solveCell(i);
    }
//    for (int i = 0; i < subProblemMatrix.length; i++) {
//      System.out.println("line: " + i + " subProbAnswer: " + subProblemMatrix[i]);
//    }
    return subProblemMatrix[subProblemMatrix.length-1];
  }

  //TODO add author stuff
  private int solveCell(int numBooksAfter) {
    if(numBooksAfter < 0) { //base case
      return 0;
    }
    if(subProblemMatrix[numBooksAfter] != 0) {
      return subProblemMatrix[numBooksAfter];
    }
    int bookNum = books.size() - numBooksAfter -1;
    Book curBook = books.get(bookNum++);
    int widthRemaining = shelfWidth - curBook.getWidth();
    int booksPlaced = 0;
    int height = curBook.getHeight() + solveCell(numBooksAfter - (++booksPlaced));
    int maxBookHeight = curBook.getHeight();
    int bestBookPlaceNum = 1;
    while(booksPlaced <= numBooksAfter && widthRemaining > 0) {
      curBook = books.get(bookNum++);
      widthRemaining -= curBook.getWidth();
      if(widthRemaining >= 0) { // Don't place book if no space
        maxBookHeight = Math.max(maxBookHeight, curBook.getHeight()); //max height of book on this shelf
        int heightIfUseThese = maxBookHeight + solveCell(numBooksAfter - (++booksPlaced));
        if(height > heightIfUseThese) {
          height = heightIfUseThese;
          bestBookPlaceNum = booksPlaced;
        }
      }
    }
    subProblemMatrix[numBooksAfter] = height;
    subProblemMatrixBooksPlaced[numBooksAfter] = bestBookPlaceNum;
    return height;
  }

  public Bookshelf makeBookshelf() {
    Bookshelf bookshelf = new Bookshelf();
    int booksToPlace = 0;
    for (int i = 0; i < subProblemMatrix.length; i++) {
      if (booksToPlace == 0) {
        booksToPlace = subProblemMatrixBooksPlaced[subProblemMatrix.length - i - 1];
        bookshelf.nextShelf();
      }
      bookshelf.addBook(books.get(i));
      booksToPlace--;
    }
    return  bookshelf;
  }
}
