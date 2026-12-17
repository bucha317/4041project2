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


  public void writeToFile() {
    //TODO finish
  }
}
