import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Bookshelf {
  private List<List<Book>> shelves;
  private int shelfID;

  /**
   * Constructor for Bookshelf.
   */
  public Bookshelf() {
    shelves = new ArrayList<>();
    shelfID = -1; //Need to start by calling nextShelf
  }

  /**
   * Adds book to the bookshelf on the current shelf.
   * Fails if nextShelf has not been run once.
   *
   * @param book book to add
   */
  public void addBook(Book book) {
    if(shelfID != -1) {
      shelves.get(shelfID).add(book);
    }
  }

  /**
   * Adds a new shelf to the bookshelf.
   * Needs to be run once before adding a book.
   */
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

  /**
   * Writes the information of the bookshelf to the given file.
   * The information is formatted with each line corresponding to 1 shelf,
   * with shelf height written on the left, followed by the books on the shelf.
   * Each book is written in the format: "title (height, width) by author", and are
   * separated by commas. The first book in the input file is the first book on the bottom shelf.
   * The total height of the bookshelf is on the last line.
   *
   * @param filename file to write to.
   */
  public void writeToFile(String filename) {
    File file = new File(filename);
    try {
      file.createNewFile();
      FileWriter fileWriter = new FileWriter(file);
      int heightSum = 0;
      for (int i = shelves.size()-1; i >= 0 ; i--) {
        int height = 0;
        StringBuilder out = new StringBuilder();
        List<Book> shelf = shelves.get(i);
        for (int j = 0; j < shelf.size(); j++) {
          Book book = shelf.get(j);
          out.append(book.getExtraStringInfo());
          out.append(",  ");
          height = Math.max(height, book.getHeight());
        }
        heightSum += height;
        out.append("\n");
        fileWriter.append("Shelf Height: ");
        fileWriter.append(Integer.toString(height));
        fileWriter.append("\t\t");
        fileWriter.append(out.toString());
      }
      fileWriter.append("Total Height: ");
      fileWriter.append(Integer.toString(heightSum));
      fileWriter.close();
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }
}
