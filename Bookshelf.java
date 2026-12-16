import java.util.ArrayList;
import java.util.List;

public class Bookshelf {
  private int shelfWidth;
  private int shelfCount;
  private List<List<Book>> shelves;

  public Bookshelf(int shelfWidth) {
    this.shelfWidth = shelfWidth;
    shelfCount = 0;
    shelves = new ArrayList<>();
  }

  public void addBook(Book book) {
  }

}
