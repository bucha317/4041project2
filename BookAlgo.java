import java.util.ArrayList;
import java.util.List;

public class BookAlgo {
  private List<Book> books;
  private List<Book> unShelvedBooks;
  private int[] subProblemMatrix;
  private int shelfWidth;

  public BookAlgo(List<Book> books, int shelfWidth) {
    this.shelfWidth = shelfWidth;
    this.books = new ArrayList<Book>(books.size());
    unShelvedBooks = new ArrayList<Book>();

    removeNotValidBooks(books, shelfWidth);
    subProblemMatrix = new int[this.books.size()];
    System.out.println(solve());
  }

  static void main() {
    List<Book> books = new ArrayList<Book>(5);
    books.add(new Book("1", "a", 1,1));
    books.add(new Book("2", "a", 3,1));
    books.add(new Book("3", "a", 4,1));
    books.add(new Book("4", "b", 1,1));
//    books.add(new Book("2", "b", 1,1));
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
    System.out.println();
    for (int i = 0; i < subProblemMatrix.length; i++) {
      System.out.println("line: " + i + " subProbAnswer: " + subProblemMatrix[i]);
    }
    return subProblemMatrix[subProblemMatrix.length-1];
  }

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
    while(booksPlaced <= numBooksAfter && widthRemaining > 0) {
      curBook = books.get(bookNum++);
      widthRemaining -= curBook.getWidth();
      if(widthRemaining >= 0) { // Don't place book if no space
        maxBookHeight = Math.max(maxBookHeight, curBook.getHeight());
        int remainHeight = solveCell(numBooksAfter - (++booksPlaced));
        int heightIfPlaceThisBook = maxBookHeight + remainHeight;
        height = Math.min(height, heightIfPlaceThisBook);
      }
    }
    subProblemMatrix[numBooksAfter] = height;
    return height;
  }
}
