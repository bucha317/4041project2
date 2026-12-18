import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class BookGenerator {
  private Random rand;
  private static final String[] authors = {"Alice", "Bob", "Carol", "Dan", "Erin", "Frank"};
  private static final String[] bookNames =
      {"The", "Final", "Sting", "Winter", "Window", "A", "Spring", "Judgment", "Summer", "Fall",
      "Birds", "Hero", "Path", "Night", "Amazing", "Apprentice", "Wind", "Golden", "Eyes", "Jewel",
      "Magician", "Star", "Sword", "Silence", "Dagger", "Dragon", "Dark", "Earth", "Fire", "Water",
      "Air", "Great", "Soul", "Valley", "Mountain", "River", "Ocean", "Plains", "Forest", "Day", "Jade",
      "War", "Ice", "Sand", "Desert", "Sun", "Glass", "City", "Hill", "Clock", "Mist", "Silver", "Steel"
      };


  /**
   * Constructor for BookGenerator.
   */
  BookGenerator() {
    rand = new Random();
  }

  /**
   * Makes 30-50 books with height and width varying from 1-5.
   *
   * @return a list of books
   */
  public List<Book> makeBooks() {
    return makeBooks(rand.nextInt(30,50), 1,5,1,5);
  }

  /**
   * Makes a list of books with given parameters.
   *
   * @param numberOfBooks number of books to make.
   * @param minHeight     minimum book height
   * @param maxHeight     maximum book height
   * @param minWidth      minimum book width
   * @param maxWidth      maximum book width
   * @return              a list of books.
   */
  public List<Book> makeBooks(int numberOfBooks, int minHeight, int maxHeight, int minWidth, int maxWidth) {
    List<Book> books = new ArrayList<>(numberOfBooks);
    int booksForAuthor = rand.nextInt(1, 10);
    int authorNum = 0;
    for (int i = 0; i < numberOfBooks; i++) {
      if(booksForAuthor == 0) {
        booksForAuthor = rand.nextInt(1, 10);
        authorNum++;
        if(authorNum == authors.length) {
          authorNum = 0;
        }
      }
      booksForAuthor--;
      books.add(makeBook(authors[authorNum], minHeight, maxHeight, minWidth, maxWidth));
    }
    return books;
  }

  /**
   * Makes a book with given author, and randomized name, width, and height
   *
   * @param author    author of book
   * @param minHeight minimum book height
   * @param maxHeight maximum book height
   * @param minWidth  minimum book width
   * @param maxWidth  maximum book width
   * @return          a new book
   */
  private Book makeBook(String author, int minHeight, int maxHeight, int minWidth, int maxWidth) {
    return new Book(
        bookNames[rand.nextInt(bookNames.length)] + " " + bookNames[rand.nextInt(bookNames.length)],
        author,
        rand.nextInt(minHeight, maxHeight),
        rand.nextInt(minWidth,maxWidth)
    );
  }

  /**
   * Makes a list of books from a file containing book information
   *
   * @param fileName                name of file with book information.
   * @return                        list of books.
   * @throws FileNotFoundException  if file doesn't exist.
   */
  public List<Book> makeBooks(String fileName) throws FileNotFoundException {
    Scanner scanner = new Scanner(new File(fileName));
    List<Book> books = new ArrayList<>();
    while (scanner.hasNextLine()) {
      String line = scanner.nextLine();
      String[] chunks = line.split(",");
      try {
        books.add(new Book(chunks[0].trim(), chunks[1].trim(), Integer.parseInt(chunks[2].trim()), Integer.parseInt(chunks[3].trim())));
      } catch (NumberFormatException _) {}
    }
    return books;
  }

  /**
   * Makes a file containing book information of a list of books, if it doesn't exist.
   *
   * @param fileName  name of file to write to
   * @param books     list of books to write to file
   * @return          true if a new file was created, false nothing done
   */
  public boolean makeBookFile(String fileName, List<Book> books) {
    File file = new File(fileName);
    try {
      if (file.exists()) {
        return false;
      }
      file.createNewFile();
      FileWriter fileWriter = new FileWriter(file);
      for (Book book: books) {
        fileWriter.append(book.getName());
        fileWriter.append(", ");
        fileWriter.append(book.getAuthor());
        fileWriter.append(", ");
        fileWriter.append(book.getHeight().toString());
        fileWriter.append(", ");
        fileWriter.append(book.getWidth().toString());
        fileWriter.append("\n");
      }
      fileWriter.close();
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    return true;
  }

  /**
   * Makes a file containing book information of a new list of books, if it doesn't exist.
   *
   * @param fileName  name of file to write to
   * @return          true if a new file was created, false nothing done
   */
  public boolean makeBookFile(String fileName) {
    return makeBookFile(fileName, makeBooks());
  }
}
