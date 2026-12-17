import java.util.ArrayList;
import java.util.List;

public class Bookshelf {
  private List<List<Book>> shelves;
  private int shelfID;

  public Bookshelf() {
    shelves = new ArrayList<>();
    shelfID = -1; //Need to start by calling nextShelf
  }

  public void addBook(Book book) {
    shelves.get(shelfID).add(book);
  }

  public void nextShelf(){
    shelfID++;
    shelves.add(new ArrayList<>());
  }

  @Override
  public String toString() {
    StringBuilder out = new StringBuilder();
    for (int i = shelves.size()-1; i >= 0 ; i--) {
      List<Book> shelf = shelves.get(i);
      out.append("\n");
      for (int j = 0; j < shelf.size(); j++) {
        out.append(shelf.get(j));
        out.append(",  ");
      }
    }
    return out.toString();
  }

  public void writeToFile() {
    //TODO finish
  }
}
