import java.util.ArrayList;
import java.util.List;

public class BookAlgo {
  private List<Book> books;
  private List<Book> unShelvedBooks;
  private int[] subProblemMatrix;
  private int[] subProblemMatrixBooksPlaced;
  private int shelfWidth;
  private Bookshelf bookshelf;
  private int authorDiscount;
  private boolean solved;

  /**
   * Algorithm for solving which books to place on which shelf.
   *
   * @param books list of books to place on bookshelf.
   * @param shelfWidth width of each shelf.
   * @param authorDiscount how much to subtract from score of shelf for
   *                       consecutive books by the same author
   */
  public BookAlgo(List<Book> books, int shelfWidth, int authorDiscount) {
    this.shelfWidth = shelfWidth;
    this.books = new ArrayList<Book>(books.size());
    unShelvedBooks = new ArrayList<Book>();
    this.authorDiscount = authorDiscount;
    addValidBooks(books, shelfWidth);

    subProblemMatrix = new int[this.books.size()];
    subProblemMatrixBooksPlaced = new int[this.books.size()];
    solved = false;
  }

  /**
   * Adds books that can fit on a shelf to the BookAlgo's list of books.
   * @param books books that might be added.
   * @param shelfWidth width of the shelf.
   */
  private void addValidBooks(List<Book> books, int shelfWidth) {
    for (Book book : books) {
      if(0 < book.getWidth() && book.getWidth() <= shelfWidth && 0 < book.getHeight()) {
        this.books.add(book);
      }
      else{
        unShelvedBooks.add(book);
      }
    }
  }

  /**
   * Solves which books to place on which shelf, and returns score.
   *  The score is (total height - total author discount), which it tries to minimize.
   *
   * @return total height - total author discount
   */
  public int solve() {
    for (int i = 0; i < subProblemMatrix.length; i++) {
      solveCell(i);
    }
    solved = true;
    int sortingScore = subProblemMatrix[subProblemMatrix.length-1];
    System.out.println("Score of chosen order: " + sortingScore);
    return sortingScore;
  }

  private int solveCell(int numBooksAfter) {
    if(numBooksAfter < 0) { //base case
      return 0;
    }
    //subProblemMatrix can have 0 because of author discount, but subProblemMatrixBooksPlaced won't,
    // and is updated iff the cell has been solved.
    if(subProblemMatrixBooksPlaced[numBooksAfter] != 0) {
      return subProblemMatrix[numBooksAfter];
    }
    int bookNum = books.size() - numBooksAfter -1;
    Book curBook = books.get(bookNum++);
    int widthRemaining = shelfWidth - curBook.getWidth();
    int booksPlaced = 0;
    int score = curBook.getHeight() + solveCell(numBooksAfter - (++booksPlaced));
    int maxBookHeight = curBook.getHeight();
    int bestBookPlaceNum = 1;
    String lastBookAuthor = curBook.getAuthor();
    int authorDiscountSum = 0;
    while(booksPlaced <= numBooksAfter && widthRemaining > 0) {
      curBook = books.get(bookNum++);
      widthRemaining -= curBook.getWidth();
      if(widthRemaining >= 0) { // Don't place book if no space
        maxBookHeight = Math.max(maxBookHeight, curBook.getHeight()); //max height of book on this shelf
        if(lastBookAuthor.equals(curBook.getAuthor())) {
          authorDiscountSum += authorDiscount;
        } else {
          lastBookAuthor = curBook.getAuthor();
        }
        int scoreIfUseThese =
            maxBookHeight + solveCell(numBooksAfter - (++booksPlaced)) - authorDiscountSum;
        if(score > scoreIfUseThese) {
          score = scoreIfUseThese;
          bestBookPlaceNum = booksPlaced;
        }
      }
    }
    subProblemMatrix[numBooksAfter] = score;
    subProblemMatrixBooksPlaced[numBooksAfter] = bestBookPlaceNum;
    return score;
  }

  /**
   * If solve has been run, makes a bookshelf with the books placed
   * according to the algorithm's choices that minimize the score.
   *
   * @return a bookshelf with books added to it in a way that minimizes score.
   */
  public Bookshelf makeBookshelf() {
    if(!solved) {
      System.out.println("Tried to make bookshelf before solving."); //This should be an exception
      return null;
    }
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
